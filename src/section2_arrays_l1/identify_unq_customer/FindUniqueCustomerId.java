package section2_arrays_l1.identify_unq_customer;

import java.util.HashMap;

public class FindUniqueCustomerId {
    public static int findUniqueCustomerId(int[] customerIds) {
        if (customerIds == null || customerIds.length == 0) return -1;
        HashMap<Integer, Integer> customers = new HashMap<>();
        for (int customerId : customerIds) {
            int customerCount = customers.getOrDefault(customerId, 0);
            customers.put(customerId, customerCount + 1);
        }
        int uniqueCustomerId = -1;
        int numUniqueCustomerIds = 0;
        for (int customerId : customers.keySet()) {
            if (customers.get(customerId) == 1) {
                uniqueCustomerId = customerId;
                numUniqueCustomerIds++;
                if (numUniqueCustomerIds > 1) return -1;
            }

        }

        return uniqueCustomerId;

    }
}
