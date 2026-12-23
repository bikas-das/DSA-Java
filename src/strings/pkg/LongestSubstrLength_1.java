/**
 * find the length of longest substring  with out repeating the
 * Character using sliding window technique
 */

package strings.pkg;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstrLength_1 {


    public static int lengthOfLongestSubstring(String s) {

        int maxLength = 0;
        int left = 0;
        int right = 0;
        Set<Character> charData = new HashSet<>();

        while (right < s.length()) {

            char rightChar = s.charAt(right);
            if (!charData.contains(rightChar)) {
                charData.add(rightChar);
                maxLength = Math.max(charData.size(), maxLength);
                right++;

            } else {
                char leftChar = s.charAt(left);
                charData.remove(leftChar);
                left++;
            }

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
