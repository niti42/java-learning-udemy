package section2_arrays_l1;

import java.util.Arrays;
import java.util.Scanner;

public class DecrementLargeInteger {
    public static int[] decrementLargeInteger(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > 0) {
                arr[i]--;
                for (int j = i + 1; j < arr.length; j++) {
                    arr[j] = 9;
                }
                return arr;
            }
        }


        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
//        int[] arr = {9, 9, 9, 9};
//        int[] arr = {1, 0, 0, 0};
//        int[] arr = {0, 0, 0, 0};
//        int[] arr = {1, 2, 0, 0};
//        int[] arr = {};
//        int[] arr = null;
        int[] result = decrementLargeInteger(arr);
        System.out.println(Arrays.toString(result));

    }
}
