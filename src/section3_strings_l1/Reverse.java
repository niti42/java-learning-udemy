package section3_strings_l1;

import java.util.Arrays;

public class Reverse {
    public static void reverse(char[] arr){
        if  (arr == null || arr.length <= 1) return;
        int start = 0;
        int end = arr.length - 1;
        while (start < end){
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args){
//        char[] arr = {'h', 'e', 'l', 'l', 'o'};
        char[] arr = {'1', '2', '3', '4', '5'};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
}
