package strings.pkg;

public class FindDulicates {

    private static String findDuplicates(String str) {

        if (str == null || str.isEmpty()) return str;

//      boolean[] seen = new boolean[256];
        boolean[] seen = new boolean[26];

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!seen[ch - 'a']) {
                seen[ch - 'a'] = true;
            } else {
                builder.append(ch);
            }
        }

        return builder.toString();
    }

    public static void main(String[] args) {
        var res1 = findDuplicates("programmings");
        System.out.println(res1);

        var res2 = findDuplicates("applesels");
        System.out.println(res2);

        var res3 = findDuplicates("aim");
        System.out.println(res3);
    }
}
