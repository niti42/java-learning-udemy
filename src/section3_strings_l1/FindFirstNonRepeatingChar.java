package section3_strings_l1;

import java.util.HashMap;

public class FindFirstNonRepeatingChar {
    public static int findFirstNonRepeatingChar(String s) {
        if (s == null || s.isEmpty()) return -1;
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < s.length(); i++) {
            if (map.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;
    }
    public static void main(String[] args) {
        String s = "leetcode";
        int output = findFirstNonRepeatingChar(s);
        System.out.println(output);
    }
}
