package loops.For;

import java.util.Scanner;

public class SumofFirstLastDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        int first = 0, last = (int) (value % 10);
        for (boolean firstPass = true; firstPass || value > 0; value /= 10) {
            firstPass = false;
            int digit = (int) (value % 10);
            first = digit;
        }
        System.out.println("First = " + first + ", last = " + last + ", sum = " + (first + last));
    }
}
