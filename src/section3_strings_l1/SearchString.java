package section3_strings_l1;

public class SearchString {
    public static int searchString(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return -1;
        }
        if (s1.isEmpty()) {
            return 0;
        }
        if (s2.length() < s1.length()) return -1;

        int lastIdx = s2.length() - s1.length();
        for (int i = 0; i <= lastIdx; i++) {
            if (s2.startsWith(s1, i)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        String s1 = "java";
        String s2 = "simple java powerful java";
        int result = searchString(s1, s2);
        System.out.println(result);
    }
}
