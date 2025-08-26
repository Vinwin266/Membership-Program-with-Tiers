package com.firstclub.membership.service;

import com.firstclub.membership.model.OrderRecord;
import com.firstclub.membership.model.User;
import com.firstclub.membership.repository.OrderRepository;
import com.firstclub.membership.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final com.firstclub.membership.repository.MembershipRepository membershipRepository;
    private final AsyncEvaluator asyncEvaluator;

    public OrderService(OrderRepository orderRepo, UserRepository userRepo,
                        com.firstclub.membership.repository.MembershipRepository membershipRepository,
                        AsyncEvaluator asyncEvaluator) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.membershipRepository = membershipRepository;
        this.asyncEvaluator = asyncEvaluator;
    }

    @Transactional
    public OrderRecord createOrder(Long userId, LocalDate date, double totalValue) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        OrderRecord order = new OrderRecord(user, date, totalValue);
        order = orderRepo.save(order);

        membershipRepository.findByUserAndStatus(user, "ACTIVE").ifPresent(m -> {
            asyncEvaluator.evaluateMembershipAsync(m.getId());
        });
        return order;
    }
}
