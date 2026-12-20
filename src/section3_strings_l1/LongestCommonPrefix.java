package section3_strings_l1;

public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        if (strs.length == 1) return strs[0];
        String refStr = strs[0];
        int lenRefStr = refStr.length();

        for (int i = 0; i < lenRefStr; i++) {
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != refStr.charAt(i)) {
                    return refStr.substring(0, i);
                }
            }
        }
        return refStr;
    }

    public static void main(String[] args) {
//        String[] input = {"dog", "dogfight", "dogged", "doggone", "doggo"};
//        String[] input = {"leetcode","leet","leeds","leedscode"};
        String[][] inputs = {
                {"leetcode", "leet"},
                {"abc", ""},
                {"dog", "racecar", "car"},
                {"lead", "load", "living", "lamb"},
                {"alone"},
                {"dog", "dogfight", "dogged", "doggone", "doggo"},
                {"leetcode", "leet", "leeds", "leedscode"},
        };

        for (String[] input : inputs) {
            String output = longestCommonPrefix(input);
            System.out.println(output);
        }

    }
}
