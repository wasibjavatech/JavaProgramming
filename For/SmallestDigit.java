package loops.For;

import java.util.Scanner;

public class SmallestDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        int best = 9;
        for (boolean firstPass = true; firstPass || value > 0; value /= 10) {
            firstPass = false;
            int digit = (int) (value % 10);
            best = Math.min(best, digit);
        }
        System.out.println("Smallest digit = " + best);
    }
}
