package com.firstclub.membership.dto;

import java.time.LocalDate;

public record MembershipResponse(Long id, Long userId, Long planId,
                                 LocalDate startDate, LocalDate endDate,
                                 String status, String tierName) {}
