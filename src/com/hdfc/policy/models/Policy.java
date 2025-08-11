package com.hdfc.policy.models;

import java.util.Objects;

public abstract class Policy {
    private final String policyId;
    private double premiumAmount;
    private int termYears;

    public Policy(String policyId, double premiumAmount, int termYears) {
        this.policyId = policyId;
        this.premiumAmount = premiumAmount;
        this.termYears = termYears;
    }


    public final String getPolicyId() {
        return policyId;
    }


    public double getPremiumAmount() {
        return premiumAmount;
    }

    public int getTermYears() {
        return termYears;
    }


    public abstract double calculateMaturityAmount();

    @Override
    public boolean equals(Object o)
    {
        if(this == o)
        {
            return true;
        }
        if(!(o instanceof Policy)) return false;
        Policy policy = (Policy) o;
        return Objects.equals(policyId,policy.policyId);
    }
    @Override
    public int hashCode()
    {
        return Objects.hash(policyId);
    }

    @Override
    public String toString() {
        return "Policy{" +
                "policyId='" + policyId + '\'' +
                ", premiumAmount=" + premiumAmount +
                ", termYears=" + termYears +
                '}';
    }
}
