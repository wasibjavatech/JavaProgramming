package loops.DoWhile;

import java.util.Scanner;

public class ReverseOrder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long value = Math.abs((long) n);
        long reverse = 0;
        do {
            int digit = (int) (value % 10);
            reverse = reverse * 10 + digit;
            value /= 10;
        } while (value > 0);
        System.out.println("Reverse = " + (n < 0 ? -reverse : reverse));
    }
}
