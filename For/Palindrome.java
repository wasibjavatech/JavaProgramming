package loops.For;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        long reverse = 0;
        for (boolean firstPass = true; firstPass || value > 0; value /= 10) {
            firstPass = false;
            int digit = (int) (value % 10);
            reverse = reverse * 10 + digit;
        }
        System.out.println(n == reverse ? "Palindrome" : "Not a palindrome");
    }
}
