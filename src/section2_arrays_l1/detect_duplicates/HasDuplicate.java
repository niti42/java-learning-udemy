package section2_arrays_l1.detect_duplicates;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class HasDuplicate {
    public static boolean hasDuplicate(int[] nums) {
        Arrays.sort(nums);
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] == nums[read - 1]) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasDuplicate1(int[] arr) {
    if(arr==null || arr.length<=1){
        return false;
    }
    Set<Integer> seen = new HashSet<>(arr.length);
    for (int num : arr) {
        if (!seen.add(num)) {
            return true;
        }
    }
    return false;
    }
}
