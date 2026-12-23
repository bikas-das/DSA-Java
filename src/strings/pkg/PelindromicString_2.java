package strings.pkg;

public class PelindromicString_2 {

    private static int countPelindromicSubString(String str, int left, int right) {
        //abbac

        int count = 0;

        while (left >= 0 && right < str.length() && str.charAt(left) == str.charAt(right)) {
            count++;
            right++;
            left--;
        }

        if (left == str.length() - 1) {
            count += str.length();
        }
        return count;
    }

    public static void main(String[] args) {

        String test = "aaa";
        int i = 0;
        int count = 0;

        while (i < test.length()) {
            count += countPelindromicSubString(test, i, i + 1);
            i++;
        }

        System.out.println(count);

    }

}
