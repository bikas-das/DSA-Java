package strings.pkg;


import java.util.Arrays;

public class MoveZerosRight {

    private static int[] moveZerosToRight(int[] arr) {

        int[] res = new int[arr.length];

        int count = 0;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {
                res[count] = arr[i];
                count++;
            }
        }

        while (count < arr.length) {
            res[count] = 0;
            count++;
        }

        return res;
    }

    public static void main(String[] args) {

        var res1 = moveZerosToRight(new int[]{3, 0, 4, 9, 0, 1});
        Arrays.stream(res1).forEach(System.out::println);
    }
}
