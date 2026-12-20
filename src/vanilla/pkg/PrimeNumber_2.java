package vanilla.pkg;

public class PrimeNumber_2 {

    private static boolean findPrimeNum(int num) {

        boolean isPrime = false;
        if (num <= 1) return false;
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
            isPrime = true;
        }
        return isPrime;
    }

    public static void main(String[] args) {

        var res1 = findPrimeNum(20);
        System.out.println(res1);

        var res2 = findPrimeNum(11);
        System.out.println(res2);

        var res3 = findPrimeNum(15);
        System.out.println(res3);

        var res4 = findPrimeNum(9);
        System.out.println(res4);

        var res5 = findPrimeNum(101);
        System.out.println(res5);
    }
}
