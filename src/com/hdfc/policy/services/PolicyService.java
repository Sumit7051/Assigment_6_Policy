// PolicyService.java
package com.hdfc.policy.services;

import com.hdfc.policy.exceptions.*;
import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.models.*;
import com.hdfc.policy.repository.Repository;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

public class PolicyService {
    private static volatile PolicyService instance;
    private static final ReentrantLock lock = new ReentrantLock();

    private final Repository<Customer> customerRepo = new Repository<>();

    private PolicyService() {}

    public static PolicyService getInstance() {
        if (instance == null) {
            lock.lock();
            try {
                if (instance == null) {
                    instance = new PolicyService();
                }
            } finally {
                lock.unlock();
            }
        }
        return instance;
    }

    public void addCustomer(Customer customer) {
        customerRepo.add(customer.getCustomerId(), customer);
    }

    public void removeCustomer(String customerId) {
        customerRepo.remove(customerId);
    }

    public void addPolicy(String customerId, String type, String policyId, double premium, int termYears)
            throws CustomerNotFoundException {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found");
        Policy policy = PolicyFactory.createPolicy(type, policyId, premium, termYears);
        customer.addPolicy(policy);
    }

    public void removePolicy(String customerId, String policyId)
            throws CustomerNotFoundException, PolicyNotFoundException {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found");
        if (!customer.getPolicies().containsKey(policyId)) {
            throw new PolicyNotFoundException("Policy not found");
        }
        customer.removePolicy(policyId);
    }

    public double calculateTotalMaturity(String customerId) throws CustomerNotFoundException {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found");
        return customer.getPolicies()
                .values()
                .stream()
                .mapToDouble(Policy::calculateMaturityAmount)
                .sum();
    }

    public void printCustomerDetails(String customerId) throws CustomerNotFoundException {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found");

        System.out.println(customer);
        customer.getPolicies().values().forEach(policy -> {
            System.out.println("  " + policy + ", Maturity: " + policy.calculateMaturityAmount());
        });
    }

    public List<Customer> listAllCustomersSortedByName() {
        // Using TreeMap to sort by customer name
        return customerRepo.getAll()
                .stream()
                .sorted(Comparator.comparing(Customer::getName))
                .collect(Collectors.toList());
    }

    public List<Policy> listAllPoliciesSortedByPremiumAmount() {
        return customerRepo.getAll()
                .stream()
                .flatMap(c -> c.getPolicies().values().stream())
                .sorted(Comparator.comparingDouble(Policy::getPremiumAmount))
                .collect(Collectors.toList());
    }

    public void iteratePoliciesUsingKeySet() {
        for (Customer customer : customerRepo.getAll()) {
            System.out.println("Customer: " + customer.getName());
            for (String policyId : customer.getPolicies().keySet()) {
                System.out.println("  Policy ID: " + policyId);
            }
        }
    }

    public void iteratePoliciesUsingEntrySet() {
        for (Customer customer : customerRepo.getAll()) {
            System.out.println("Customer: " + customer.getName());
            for (Map.Entry<String, Policy> entry : customer.getPolicies().entrySet()) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue());
            }
        }
    }

    public void iteratePoliciesUsingForEach() {
        customerRepo.getAll().forEach(customer -> {
            System.out.println("Customer: " + customer.getName());
            customer.getPolicies().forEach((id, policy) -> {
                System.out.println("  " + id + ": " + policy);
            });
        });
    }

    // Export customer data to Map<String, List<String>> where key = customer name, value = list of policy IDs
    public Map<String, List<String>> exportCustomerData() {
        Map<String, List<String>> exportMap = new HashMap<>();
        for (Customer customer : customerRepo.getAll()) {
            List<String> policyIds = new ArrayList<>(customer.getPolicies().keySet());
            exportMap.put(customer.getName(), policyIds);
        }
        return exportMap;
    }

    // Getter for customer repository for external use (e.g., testing)
    public Repository<Customer> getCustomerRepository() {
        return customerRepo;
    }
}
