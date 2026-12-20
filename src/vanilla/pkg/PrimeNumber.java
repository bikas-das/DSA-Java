package vanilla.pkg;

public class PrimeNumber {

    private static boolean isPrime(int num) {

        if (num <= 1) return false;
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        var res1 = isPrime(20);
        System.out.println(res1);

        var res2 = isPrime(11);
        System.out.println(res2);

        var res3 = isPrime(15);
        System.out.println(res3);

        var res4 = isPrime(9);
        System.out.println(res4);

        var res5 = isPrime(101);
        System.out.println(res5);
    }
}
