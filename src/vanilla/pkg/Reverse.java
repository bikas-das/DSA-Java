package vanilla.pkg;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("give your number input: ");
        int num = sc.nextInt();
        int rev = 0;

        while (num != 0) {
            int rightMost = num % 10;
            rev = rev * 10 + rightMost;
            num /= 10;
        }
        System.out.println("reverse num : " + rev);
    }
}
