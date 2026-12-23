package strings.pkg;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagram_2 {

    private static String computeHash(String str) {

        int[] arr = new int[26];
        StringBuilder sb = new StringBuilder();

        for (char ch : str.toCharArray()) {
            arr[ch - 'a']++;
        }

        for (int data : arr) {
            sb.append(data);
            sb.append("$");
        }
        return sb.toString();
    }


    private static List<List<String>> getAnagramGroups(String[] strings) {

        List<List<String>> result = new ArrayList<>();
        Map<String, Integer> mapData = new HashMap<>();

        for (int i = 0; i < strings.length; i++) {

            var key = computeHash(strings[i]);

            if (!mapData.containsKey(key)) {
                mapData.put(key, result.size());
                result.add(new ArrayList<>());
            }

            result.get(mapData.get(key)).add(strings[i]);

        }
        return result;
    }

    public static void main(String[] args) {

        List<List<String>> res = new ArrayList<>();
        String[] arr = {"act", "god", "cat", "dog", "tac"};

        res = getAnagramGroups(arr);

        for (List<String> data : res) {
            for (String value : data) {
                System.out.print(value + " ");
            }
        }
    }
}
