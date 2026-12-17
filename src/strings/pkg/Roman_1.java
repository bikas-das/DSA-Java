package strings.pkg;

import java.util.HashMap;
import java.util.Map;

public class Roman_1 {

    static Map<Character, Integer> romanMap = new HashMap<>();

    private static void initValues() {
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
        romanMap.put('D', 500);
        romanMap.put('M', 1000);
    }


    private static int getDecimal(String str) {

        int res = 0;
        for (int i = 0; i < str.length(); i++) {
            if ((i + 1) < str.length() && romanMap.get(str.charAt(i)) < romanMap.get(str.charAt(i + 1))) {
                res += romanMap.get(str.charAt(i + 1)) - romanMap.get(str.charAt(i));
                i++;
            } else {
                res += romanMap.get(str.charAt(i));
            }
        }
        return res;
    }


    public static void main(String[] args) {

        initValues();
        var res1 = getDecimal("MCMXCIV");
        System.out.println(res1);

        var res3 = getDecimal("MCMIV");
        System.out.println(res3);

        var res2 = getDecimal("LVIII");
        System.out.println(res2);


    }
}
