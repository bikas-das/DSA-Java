package strings.pkg;

import java.util.HashMap;
import java.util.Map;

public class LongestSubStringTest {

    public static String longestSubString(String s) {

        int left = 0;
        int bestStart = 0;
        int maxLen = 0;
        Map<Character, Integer> mapData = new HashMap<>();

        int currentLength = 0;
        for (int right = 0; right < s.length(); right++) {

            char rightChar = s.charAt(right);

            if (mapData.containsKey(rightChar)) {
                left = Math.max(left, mapData.get(rightChar) + 1);
            }

            mapData.put(rightChar, right);
            currentLength = right - left + 1;

            /**
             *   for res-2 the max is locked  and never executed this block
             *   for updated left vals and eventually "0" is assigned as value
             *
             * for res-1 this block is executed frequently and at the end too.
             * so update left = 4 is assigned ...
             *
             */

            if (currentLength > maxLen) {
                maxLen = currentLength;
                bestStart = left;
            }


        }
        return s.substring(bestStart, bestStart + maxLen);

    }

    public static void main(String[] args) {
        String res = longestSubString("abba");
        System.out.println(res);

        var res1 = longestSubString("abbaabcd");
        System.out.println(res1);

        var res2 = longestSubString("abcdefabcbb");
        System.out.println(res2);

        var res3 = longestSubString("abacdefabcbb");
        System.out.println(res3);

        var res4 = longestSubString("aaa");
        System.out.println(res4);
    }
}





