package strings.pkg;

import java.util.Map;

public class Roman_2 {
    static Map<Character, Integer> romanMap = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000
    );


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

        var res1 = getDecimal("MCMXCIV");
        System.out.println(res1);

        var res3 = getDecimal("MCMIV");
        System.out.println(res3);

        var res2 = getDecimal("LVIII");
        System.out.println(res2);


    }

}
