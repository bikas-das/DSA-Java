package strings.pkg;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstrLength_2 {

    public static int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int left = 0;
        Map<Character, Integer> mapData = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);

            if (mapData.containsKey(rightChar)) {

                left = Math.max(left, mapData.get(rightChar) + 1);
            }

            mapData.put(rightChar, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }


    public static void main(String[] args) {
        var res = lengthOfLongestSubstring("abba");
        System.out.println(res);

        var res1 = lengthOfLongestSubstring("abbaabcd");
        System.out.println(res1);

        var res2 = lengthOfLongestSubstring("abcdefabcbb");
        System.out.println(res2);
    }

}
