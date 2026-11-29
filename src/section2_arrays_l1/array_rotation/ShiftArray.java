package section2_arrays_l1.array_rotation;

public class ShiftArray {
    public static int[] shiftArray(int[] arr, int n) {
        if(arr == null || arr.length<=1) return arr;

        n = n%arr.length;
        if(n<0){
            n = n+arr.length;
        }
        if(n==0) return arr;
        reverse(arr, 0, arr.length-1);
        reverse(arr, 0, n-1);
        reverse(arr, n, arr.length-1);
        return arr;
    }
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

    }
}
