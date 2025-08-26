package com.firstclub.membership.controller;

import com.firstclub.membership.model.MembershipTier;
import com.firstclub.membership.repository.MembershipTierRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tiers")
public class TierController {
    private final MembershipTierRepository tierRepo;

    public TierController(MembershipTierRepository tierRepo) { this.tierRepo = tierRepo; }

    @GetMapping
    public List<MembershipTier> getTiers() { return tierRepo.findAll(); }
}
