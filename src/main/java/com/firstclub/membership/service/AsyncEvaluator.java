package com.firstclub.membership.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncEvaluator {
    private final MembershipService membershipService;

    public AsyncEvaluator(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @Async("taskExecutor")
    public void evaluateMembershipAsync(Long membershipId) {
        membershipService.getMembershipRepository()
                .findById(membershipId)
                .ifPresent(membershipService::evaluateAndAssignTier);
    }
}
