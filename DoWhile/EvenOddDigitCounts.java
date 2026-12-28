package loops.DoWhile;

import java.util.Scanner;

public class EvenOddDigitCounts {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        int even = 0, odd = 0;
        do {
            int digit = (int) (value % 10);
            if (digit % 2 == 0) even++;
            else odd++;
            value /= 10;
        } while (value > 0);
        System.out.println("Even = " + even + ", odd = " + odd);
    }
}
