package com.hdfc.policy.interfaces;

public interface Renewable {
        void renew();

        default void notifyRenewal() {
            System.out.println("Your policy is due for renewal.");
        }

        static void printRenewableInfo() {
            System.out.println("Renewable policies can be extended upon term completion.");
        }
    }
