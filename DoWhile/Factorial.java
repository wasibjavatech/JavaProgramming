package loops.DoWhile;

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
        int i = n;
        if (i > 1) {
            do {
                result *= i--;
            } while (i > 1);
        }
        System.out.println(n + "! = " + result);
    }
}
