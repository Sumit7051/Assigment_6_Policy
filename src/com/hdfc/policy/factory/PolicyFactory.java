// PolicyFactory.java
package com.hdfc.policy.factory;

import com.hdfc.policy.models.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class PolicyFactory {
    private static final Map<String, Function<Object[], Policy>> registry = new HashMap<>();

    static {
        registry.put("LIFE", args -> new LifeInsurancePolicy((String) args[0], (double) args[1], (int) args[2]));
        registry.put("HEALTH", args -> new HealthInsurancePolicy((String) args[0], (double) args[1], (int) args[2]));
        registry.put("TERM", args -> new TermInsurancePolicy((String) args[0], (double) args[1], (int) args[2]));
    }

    public static Policy createPolicy(String type, String policyId, double premium, int termYears) {
        Function<Object[], Policy> constructor = registry.get(type.toUpperCase());
        if (constructor != null) {
            return constructor.apply(new Object[]{policyId, premium, termYears});
        }
        throw new IllegalArgumentException("Invalid policy type: " + type);
    }
}
