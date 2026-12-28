package loops.For;

import java.util.Scanner;

public class DigitCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        int count = 0;
        for (boolean firstPass = true; firstPass || value > 0; value /= 10) {
            firstPass = false;
            count++;
        }
        System.out.println("Digit count = " + count);
    }
}
