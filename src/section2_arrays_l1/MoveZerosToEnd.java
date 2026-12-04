package section2_arrays_l1;

import java.util.Arrays;

public class MoveZerosToEnd {
    public static void moveZerosToEnd(int[] nums){
        if  (nums == null || nums.length == 0) return;
        int writeIndex = 0;
        for (int i = 0; i < nums.length; i++){
            if (nums[i] !=0){
                nums[writeIndex] = nums[i];
                writeIndex++;
            }
        }
        Arrays.fill(nums, writeIndex, nums.length, 0);
    }
    public static void main(String[] args){
//        int[] nums = {0, 1, 0, 3, 12};
        int[] nums =  {4, 0, 5, 0, 3, 0};
        moveZerosToEnd(nums);
        System.out.println(Arrays.toString(nums));
    }
}
