package com.hdfc.policy;

import com.hdfc.policy.exceptions.*;
import com.hdfc.policy.models.Customer;
import com.hdfc.policy.services.PolicyService;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        try {
            PolicyService service = getPolicyService();

            // customers sorted by name
            List<Customer> sortedCustomers = service.listAllCustomersSortedByName();
            System.out.println("Customers sorted by name:");
            sortedCustomers.forEach(System.out::println);

            //policies sorted by premium amount
            System.out.println("\nAll policies sorted by premium:");
            service.listAllPoliciesSortedByPremiumAmount().forEach(System.out::println);

            //total maturity amount
            double maturityAlice = service.calculateTotalMaturity("C0001");
            System.out.println("\nTotal maturity amount for Jhon Wick: " + maturityAlice);

            // Print customer details
            System.out.println("\nCustomer details:");
            service.printCustomerDetails("C0001");

            // Iterate policies using different methods
            System.out.println("\nIterate using keySet:");
            service.iteratePoliciesUsingKeySet();

            System.out.println("\nIterate using entrySet:");
            service.iteratePoliciesUsingEntrySet();

            System.out.println("\nIterate using forEach:");
            service.iteratePoliciesUsingForEach();

            // Export data
            Map<String, List<String>> export = service.exportCustomerData();
            System.out.println("\nExported customer data:");
            export.forEach((name, policies) -> {
                System.out.println(name + ": " + policies);
            });

            // Remove a policy
            service.removePolicy("C0001", "P001");
            System.out.println("\nAfter removing policy P001 from Jhon Wick:");
            service.printCustomerDetails("C0001");

            // Remove a customer
            service.removeCustomer("C0002");
            System.out.println("\nAfter removing customer Hridesh Singh:");
            service.listAllCustomersSortedByName().forEach(System.out::println);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static PolicyService getPolicyService() throws CustomerNotFoundException {
        PolicyService service = PolicyService.getInstance();

        // Add customers
        Customer c1 = new Customer("C0001", "Jhon Wick", 30);
        Customer c2 = new Customer("C0002", "Hridesh Singh", 45);
        service.addCustomer(c1);
        service.addCustomer(c2);

        // Add policies via factory through service
        service.addPolicy("C0001", "LIFE", "P001", 10000, 20);
        service.addPolicy("C0001", "HEALTH", "P002", 5000, 10);
        service.addPolicy("C0002", "TERM", "P003", 7000, 15);
        return service;
    }
}
