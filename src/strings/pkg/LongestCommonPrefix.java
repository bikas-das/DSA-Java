package strings.pkg;

import java.util.Arrays;

public class LongestCommonPrefix {

    private static String findLongestCommonPrefix(String[] arr) {

        Arrays.sort(arr);
        String first = arr[0];
        String last = arr[arr.length - 1];

        int i = 0;
        String commonPrefix = "";
        while (i <= first.length() - 1) {
            if (first.charAt(i) == last.charAt(i)) {
                commonPrefix += first.charAt(i);
            }

            i++;
        }


        return commonPrefix;
    }

    public static void main(String[] args) {


        var res1 = findLongestCommonPrefix(new String[]{"apple", "ape", "apply", "appi"});
        System.out.println(res1);

        var res2 = findLongestCommonPrefix(new String[]{"geeksforgeeks", "geeks", "geek", "geezer"});
        System.out.println(res2);


    }
}
