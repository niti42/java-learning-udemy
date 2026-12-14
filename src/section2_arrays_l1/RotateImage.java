package section2_arrays_l1;

import java.util.Arrays;

public class RotateImage {
    public static int[][] rotateImage(int[][] image) {
        if (image == null || image.length == 0 || image[0].length == 0) return image;
        int top = 0;
        int bottom = image.length - 1;
        while (top < bottom) {
            int[] temp = image[top];
            image[top] = image[bottom];
            image[bottom] = temp;
            top++;
            bottom--;
        }
        for (int[] row : image) {
            reverseRow(row);
        }
        return  image;
    }
    public static void reverseRow(int[] row) {
        int left = 0;
        int right = row.length - 1;
        while (left < right) {
            int temp = row[left];
            row[left] = row[right];
            row[right] = temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args) {
//        int[][] image = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] image = {{1, 2}, {3, 4}};
        int[][] result = rotateImage(image);
        System.out.println(Arrays.deepToString(result));
    }
}
