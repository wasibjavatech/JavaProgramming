package loops.For;

import java.util.Scanner;

public class CountEvenAndDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        int even = 0, odd = 0;
        for (boolean firstPass = true; firstPass || value > 0; value /= 10) {
            firstPass = false;
            int digit = (int) (value % 10);
            if (digit % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Even = " + even + ", odd = " + odd);
    }
}
