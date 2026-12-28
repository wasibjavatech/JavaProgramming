package loops.DoWhile;

import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        int count = 0;
        do {
            count++;
            value /= 10;
        } while (value > 0);
        System.out.println("Digit count = " + count);
    }
}
