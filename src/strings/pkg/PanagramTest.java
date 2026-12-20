package strings.pkg;

import java.util.Arrays;

public class PanagramTest {

    static boolean[] arr = new boolean[26];

    private static boolean isPanagram(String s1) {

        s1 = s1.replaceAll("\\s", "");

        Arrays.fill(arr, false);

        for (Character ch : s1.toCharArray()) {

            if (ch >= 'a' && ch <= 'z') {
                arr[ch - 'a'] = true;
            } else {
                arr[ch - 'A'] = true;
            }
        }

        for (boolean data : arr) {
            if (!data) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        var res = isPanagram("The quick brown fox jumps over the lazy dog");
        System.out.println(res);

        var res2 = isPanagram("the lazy dog");
        System.out.println(res2);

        var res3 = isPanagram("AbcdefghijklmNopqrstuvwxyZ");
        System.out.println(res3);

    }
}
