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
        ArrayList<Integer> commonCustomerId = new ArrayList<>();

        for (int customerId : dataset2) {
            int count = customerIdCountDs1.getOrDefault(customerId, 0);
            if (count>0) {
                commonCustomerId.add(customerId);
                customerIdCountDs1.put(customerId, count - 1);
            }
        }

        return commonCustomerId.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] dataset1 = {1, 2, 3, 4, 5, 3, 4};
        int[] dataset2 = {4, 5, 6, 3, 3, 3, 7, 8};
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
