package vanilla.pkg;

import java.util.HashMap;
import java.util.Map;

public class Occurences {
    public static void main(String[] args) {
        var res = findOccurences("apple");
        System.out.println(res);

        var res1 = findOccurences("tangoota");
        System.out.println(res1);
    }

    private static Map<Character, Integer> findOccurences(String str) {
        Map<Character, Integer> resultMap = new HashMap<>();
        for (char c : str.toCharArray()){
            if(resultMap.containsKey(c)){
                resultMap.put(c, resultMap.get(c) + 1);
            } else {
                resultMap.put(c, 1);
            }
        }
        return resultMap;
    }
}
