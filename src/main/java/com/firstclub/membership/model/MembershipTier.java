package com.firstclub.membership.model;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "membership_tiers")
public class MembershipTier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int minOrders;
    private double minOrderValue;
    private String requiredCohort;
    private double discountPercent;
    private boolean freeDelivery;
    private boolean earlyAccess;
    private boolean expressDelivery;
    private boolean prioritySupport;

    public MembershipTier() {}

    public MembershipTier(String name, int minOrders, double minOrderValue, String requiredCohort,
                          double discountPercent, boolean freeDelivery, boolean earlyAccess,
                          boolean expressDelivery, boolean prioritySupport) {
        this.name = name;
        this.minOrders = minOrders;
        this.minOrderValue = minOrderValue;
        this.requiredCohort = requiredCohort;
        this.discountPercent = discountPercent;
        this.freeDelivery = freeDelivery;
        this.earlyAccess = earlyAccess;
        this.expressDelivery = expressDelivery;
        this.prioritySupport = prioritySupport;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getMinOrders() { return minOrders; }
    public void setMinOrders(int minOrders) { this.minOrders = minOrders; }
    public double getMinOrderValue() { return minOrderValue; }
    public void setMinOrderValue(double minOrderValue) { this.minOrderValue = minOrderValue; }
    public String getRequiredCohort() { return requiredCohort; }
    public void setRequiredCohort(String requiredCohort) { this.requiredCohort = requiredCohort; }
    public double getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(double discountPercent) { this.discountPercent = discountPercent; }
    public boolean isFreeDelivery() { return freeDelivery; }
    public void setFreeDelivery(boolean freeDelivery) { this.freeDelivery = freeDelivery; }
    public boolean isEarlyAccess() { return earlyAccess; }
    public void setEarlyAccess(boolean earlyAccess) { this.earlyAccess = earlyAccess; }
    public boolean isExpressDelivery() { return expressDelivery; }
    public void setExpressDelivery(boolean expressDelivery) { this.expressDelivery = expressDelivery; }
    public boolean isPrioritySupport() { return prioritySupport; }
    public void setPrioritySupport(boolean prioritySupport) { this.prioritySupport = prioritySupport; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MembershipTier)) return false;
        MembershipTier that = (MembershipTier) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() { return Objects.hash(getId()); }
}
