package loops.While;

import java.util.Scanner;

public class FirstLast {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        int first = 0, last = (int) (value % 10);
        while (value > 0) {
            int digit = (int) (value % 10);
            first = digit;
            value /= 10;
        }
        System.out.println("First = " + first + ", last = " + last + ", sum = " + (first + last));
    }
}
