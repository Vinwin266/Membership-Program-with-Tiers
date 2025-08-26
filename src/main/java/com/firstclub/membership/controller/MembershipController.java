package com.firstclub.membership.controller;

import com.firstclub.membership.dto.MembershipResponse;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.model.Membership;
import com.firstclub.membership.service.MembershipService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/{userId}/membership")
public class MembershipController {
    private final MembershipService membershipService;

    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @PostMapping("/subscribe")
    public ResponseEntity<MembershipResponse> subscribe(@PathVariable Long userId,
                                                        @Valid @RequestBody SubscribeRequest req) {
        Membership m = membershipService.subscribe(userId, req.planId());
        MembershipResponse resp = toDto(m);
        return ResponseEntity.ok(resp);
    }

    @PutMapping("/change")
    public ResponseEntity<MembershipResponse> changePlan(@PathVariable Long userId,
                                                         @Valid @RequestBody SubscribeRequest req) {
        Membership m = membershipService.changePlan(userId, req.planId());
        MembershipResponse resp = toDto(m);
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping("/cancel")
    public ResponseEntity<Void> cancel(@PathVariable Long userId) {
        membershipService.cancel(userId);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<MembershipResponse> getActive(@PathVariable Long userId) {
        return membershipService.getMembershipForUser(userId)
                .map(this::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    private MembershipResponse toDto(Membership m) {
        return new MembershipResponse(
                m.getId(),
                m.getUser() != null ? m.getUser().getId() : null,
                m.getPlan() != null ? m.getPlan().getId() : null,
                m.getStartDate(),
                m.getEndDate(),
                m.getStatus(),
                m.getTierName()
        );
    }
}
