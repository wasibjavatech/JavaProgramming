package loops.DoWhile;

import java.util.Scanner;

public class DigitProduct {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        long product = 1;
        do {
            int digit = (int) (value % 10);
            product *= digit;
            value /= 10;
        } while (value > 0);
        System.out.println("Digit product = " + product);
    }
}
