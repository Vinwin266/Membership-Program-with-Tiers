package com.firstclub.membership.controller;

import com.firstclub.membership.model.MembershipPlan;
import com.firstclub.membership.repository.MembershipPlanRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class PlanController {
    private final MembershipPlanRepository planRepo;

    public PlanController(MembershipPlanRepository planRepo) { this.planRepo = planRepo; }

    @GetMapping
    public List<MembershipPlan> getPlans() { return planRepo.findAll(); }
}
