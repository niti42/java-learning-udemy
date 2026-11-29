package section2_arrays_l1.identify_unq_customer;

public class Main {
    public static void main(String[] args) {
        int[] customerIDs = {10, 20, 30, 40, 50, 60, 10, 20, 30, 40, 50};
        int uniqueCustomerId = FindUniqueCustomerId.findUniqueCustomerId(customerIDs);
        System.out.println(uniqueCustomerId);

    }
}
