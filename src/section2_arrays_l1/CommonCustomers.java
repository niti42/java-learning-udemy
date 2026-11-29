package section2_arrays_l1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;


public class CommonCustomers {

    public static int[] commonCustomers(int[] dataset1, int[] dataset2) {
        if(dataset1==null || dataset2==null||dataset1.length==0 || dataset2.length==0){
            return new int[0];
        }
        HashMap<Integer, Integer> customerIdCountDs1 = countCustomerId(dataset1);
        HashMap<Integer, Integer> customerIdCountDs2 = countCustomerId(dataset2);
        HashMap<Integer, Integer> commonIdCounts = new HashMap<>();
        ArrayList<Integer> commonCustomerId = new ArrayList<>();

        for (int customerId : customerIdCountDs1.keySet()) {
            if (customerIdCountDs2.containsKey(customerId)) {
                int minCount = Math.min(customerIdCountDs1.get(customerId), customerIdCountDs2.get(customerId));
                commonIdCounts.put(customerId, minCount);
            }
        }

        for (int customerId : commonIdCounts.keySet()) {
            for (int i = 0; i < commonIdCounts.get(customerId); i++) {
                commonCustomerId.add(customerId);
            }
        }

        return commonCustomerId.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] dataset1 = {1, 2, 3, 4, 5};
        int[] dataset2 = {6, 7, 8};
        int[] common = commonCustomers(dataset1, dataset2);
        System.out.println(Arrays.toString(common));

    }

    private static HashMap<Integer, Integer> countCustomerId(int[] dataset) {
        HashMap<Integer, Integer> customers = new HashMap<>();
        for (int customerId : dataset) {
            int customerCount = customers.getOrDefault(customerId, 0);
            customers.put(customerId, customerCount + 1);

        }
        return customers;
    }
}
