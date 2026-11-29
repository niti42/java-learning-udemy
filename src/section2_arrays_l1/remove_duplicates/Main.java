package section2_arrays_l1.remove_duplicates;

public class Main {
    public static void main(String[] args) {
        int[] myArray = {3,1,5,7,5,9,5,5,6,5,5};
        int num_unique = RemoveDuplicates.removeDuplicates2(myArray);
        System.out.println(num_unique);
    }
}
