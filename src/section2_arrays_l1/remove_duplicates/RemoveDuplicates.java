package section2_arrays_l1.remove_duplicates;

import java.util.Arrays;

public class RemoveDuplicates {
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0 ) return 0;
        int unq_count = 1;
        for (int i = 1; i < nums.length; i++) {
            boolean is_duplicate = false;
            for (int j = 0; j < i; j++) {
                if (nums[i] == nums[j]) {
                    is_duplicate = true;
                    break;
                }
            }
            if (!is_duplicate) {
                unq_count++;
            }
        }
        return unq_count;

    }

    public static int removeDuplicates2(int[] nums) {
        if (nums.length == 0) return 0;
        Arrays.sort(nums);
        int write = 1;
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[write - 1]) {
                nums[write] = nums[read];
                write++;
            }
        }
        return write;
    }

}


