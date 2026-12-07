package section2_arrays_l1;

import java.util.Arrays;
import java.util.HashMap;

public class FindProductIndices {
    public static int[] findProductIndices(int[] prices, int target) {
        if (prices == null || prices.length == 0) {return new int[] {-1,-1};}
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int i = 0; i < prices.length; i++) {
            int compliment = target - prices[i];
            if (map.containsKey(compliment)) {
                return new int[] {map.get(compliment), i};
            }
            map.put(prices[i], i);
        }
        return new int[] {-1,-1};
    }
    public static void main(String[] args) {
        int[] prices = new int[] {10, 20, 30, 40, 50};
        int target = 150;
        int[] result = findProductIndices(prices, target);
        System.out.println(Arrays.toString(result));
    }
}
