package strings.pkg;

import java.util.Arrays;

public class AnagramTest {

    static int[] arr = new int[26];

    private static boolean isAnagram(String s1, String s2) {

        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();

        Arrays.fill(arr, 0);

        for (Character ch : s1.toCharArray()) {
            arr[ch - "a".charAt(0)]++;
        }

        for (Character ch : s2.toCharArray()) {
            arr[ch - "a".charAt(0)]--;
        }

        for (int data : arr){
            if (data != 0){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        var res1 = isAnagram("sadsd", "erert");
        System.out.println(res1);

        var res2 = isAnagram("sad", "das");
        System.out.println(res2);

        var res3 = isAnagram("no", "on");
        System.out.println(res3);

        var res4 = isAnagram("rat", "art");
        System.out.println(res4);

        var res5 = isAnagram("queen", "neequ");
        System.out.println(res5);

        var res6 = isAnagram("Listen", "Silent");
        System.out.println(res6);

        var res7 = isAnagram("Dormitory", "Dirty room");
        System.out.println(res7);

        var res8 = isAnagram("hello", "world");
        System.out.println(res8);

    }
}
