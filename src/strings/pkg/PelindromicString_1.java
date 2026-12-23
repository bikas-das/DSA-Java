package strings.pkg;

public class PelindromicString_1 {

    private static int countPelindromicSubString(String str, int left, int right) {

        //abbac

        int count = 0;

        while (left >= 0 && right < str.length() && str.charAt(left) == str.charAt(right)) {
            count++;
            right++;
            left--;
        }
        return count;
    }

    public static void main(String[] args) {

        String test = "abbac";
        int i = 0;
        int count = 0;

        while (i < test.length()) {
            count += countPelindromicSubString(test, i, i);
            count += countPelindromicSubString(test, i, i + 1);
            i++;
        }

        System.out.println(count);

    }
}
