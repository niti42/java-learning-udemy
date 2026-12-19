package section3_strings_l1;

import java.util.HashMap;

public class IsAnagram {
    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return false;
        }
        s1 = s1.replaceAll("\\s+", "").toLowerCase();
        s2 = s2.replaceAll("\\s+", "").toLowerCase();
        if (s1.length() != s2.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : s1.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);`git status`
        }
        for  (char c : s2.toCharArray()) {
            int count = map.getOrDefault(c, 0);
            if (count == 0) {
                return false;
            }
            map.put(c, count - 1);

        }
        return true;
    }
    public static void main(String[] args) {
        String s1 = "i am lord voldemort";
        String s2 = "tom marvolo riddle";
        boolean output = isAnagram(s1, s2);
        System.out.println(output);
    }
}
