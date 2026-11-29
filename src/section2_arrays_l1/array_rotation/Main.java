package section2_arrays_l1.array_rotation;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = {10};
        int[] reversed = ShiftArray.shiftArray(arr, 1);
        System.out.println(Arrays.toString(reversed));
    }

}
