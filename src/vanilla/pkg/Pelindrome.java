package vanilla.pkg;

public class Pelindrome {
    public static void main(String[] args) {

        var res = checkPelindrome("mom");
        System.out.println(res);

        var res1 = checkPelindrome("dad");
        System.out.println(res1);

        var res2 = checkPelindrome("nani");
        System.out.println(res2);
    }

    static boolean checkPelindrome(String str) {

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
