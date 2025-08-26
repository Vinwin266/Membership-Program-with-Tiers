package com.firstclub.membership.service;

import com.firstclub.membership.model.*;
import com.firstclub.membership.repository.*;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MembershipService {
    private final MembershipRepository membershipRepo;
    private final UserRepository userRepo;
    private final MembershipPlanRepository planRepo;
    private final MembershipTierRepository tierRepo;
    private final OrderRepository orderRepo;
    private final TransactionTemplate txTemplate;

    public MembershipService(MembershipRepository membershipRepo, UserRepository userRepo,
                             MembershipPlanRepository planRepo, MembershipTierRepository tierRepo,
                             OrderRepository orderRepo, PlatformTransactionManager txManager) {
        this.membershipRepo = membershipRepo;
        this.userRepo = userRepo;
        this.planRepo = planRepo;
        this.tierRepo = tierRepo;
        this.orderRepo = orderRepo;
        this.txTemplate = new TransactionTemplate(txManager);
    }

    public Membership subscribe(Long userId, Long planId) {
        int maxRetries = 3;
        while (true) {
            try {
                return txTemplate.execute((TransactionCallback<Membership>) status -> doSubscribe(userId, planId));
            } catch (OptimisticLockingFailureException ex) { // ✅ only superclass
                if (--maxRetries <= 0) throw ex;
            }
        }
    }

    private Membership doSubscribe(Long userId, Long planId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        MembershipPlan plan = planRepo.findById(planId).orElseThrow(() -> new RuntimeException("Plan not found"));

        membershipRepo.findByUserAndStatus(user, "ACTIVE").ifPresent(existing -> {
            existing.setStatus("CANCELLED");
            existing.setEndDate(LocalDate.now());
            membershipRepo.save(existing);
        });

        Membership m = new Membership();
        m.setUser(user);
        m.setPlan(plan);
        LocalDate start = LocalDate.now();
        m.setStartDate(start);
        m.setEndDate(start.plusMonths(plan.getDurationMonths()));
        m.setStatus("ACTIVE");
        m.setTierName("NONE");

        m = membershipRepo.save(m);
        evaluateAndAssignTier(m);
        return m;
    }

    public Membership changePlan(Long userId, Long newPlanId) {
        int maxRetries = 3;
        while (true) {
            try {
                return txTemplate.execute((TransactionCallback<Membership>) status -> doChangePlan(userId, newPlanId));
            } catch (OptimisticLockingFailureException ex) { // ✅ only superclass
                if (--maxRetries <= 0) throw ex;
            }
        }
    }

    private Membership doChangePlan(Long userId, Long newPlanId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Membership m = membershipRepo.findByUserAndStatus(user, "ACTIVE")
                .orElseThrow(() -> new RuntimeException("No active membership to change"));
        MembershipPlan newPlan = planRepo.findById(newPlanId).orElseThrow(() -> new RuntimeException("Plan not found"));

        LocalDate now = LocalDate.now();
        m.setPlan(newPlan);
        m.setStartDate(now);
        m.setEndDate(now.plusMonths(newPlan.getDurationMonths()));
        m = membershipRepo.save(m);
        evaluateAndAssignTier(m);
        return m;
    }

    @Transactional
    public void cancel(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        membershipRepo.findByUserAndStatus(user, "ACTIVE").ifPresent(m -> {
            m.setStatus("CANCELLED");
            m.setEndDate(LocalDate.now());
            membershipRepo.save(m);
        });
    }

    @Transactional(readOnly = true)
    public Optional<Membership> getMembershipForUser(Long userId) {
        return userRepo.findById(userId)
                .flatMap(user -> membershipRepo.findByUserAndStatus(user, "ACTIVE"));
    }

    @Transactional
    public void evaluateAndAssignTier(Membership m) {
        User user = m.getUser();
        LocalDate from = LocalDate.now().minusMonths(3);
        List<OrderRecord> orders = orderRepo.findByUserAndOrderDateAfter(user, from);
        int orderCount = orders.size();
        double totalValue = orders.stream().mapToDouble(OrderRecord::getTotalValue).sum();

        List<MembershipTier> tiers = tierRepo.findAllByOrderByMinOrdersDesc();
        String assigned = "NONE";
        for (MembershipTier tier : tiers) {
            boolean cohortOk = "ANY".equalsIgnoreCase(tier.getRequiredCohort()) ||
                    (user.getCohort() != null && user.getCohort().equalsIgnoreCase(tier.getRequiredCohort()));
            if (orderCount >= tier.getMinOrders() && totalValue >= tier.getMinOrderValue() && cohortOk) {
                assigned = tier.getName();
                break;
            }
        }
        m.setTierName(assigned);
        membershipRepo.save(m);
    }

    // expose for async helper
    public MembershipRepository getMembershipRepository() {
        return this.membershipRepo;
    }
}
