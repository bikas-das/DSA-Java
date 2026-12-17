package strings.pkg;

public class Decimal_1 {

    private static String toRoman(int val){
        String[] m = {"", "M", "MM", "MMM"};
        String[] c = {"", "C", "CC", "CCC", "CD",
                "D", "DC", "DCC", "DCCC", "CM"};
        String[] x = {"", "X", "XX", "XXX", "XL",
                "L", "LX", "LXX", "LXXX", "XC"};
        String[] i = {"", "I", "II", "III", "IV",
                "V", "VI", "VII", "VIII", "IX"};

        // Converting to roman
        String thousands = m[val / 1000];
        String hundreds = c[(val % 1000) / 100];
        String tens = x[(val % 100) / 10];
        String ones = i[val % 10];

        String ans = thousands + hundreds + tens + ones;

        return ans;
    }
    public static void main(String[] args) {

        int val = 3549;
        System.out.println(toRoman(val));
    }
}
