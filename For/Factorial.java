package loops.For;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        if (n < 0 || n > 20) {
            System.out.println("Enter a number from 0 to 20 for a long factorial.");
            return;
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        System.out.println(n + "! = " + result);
    }
}
