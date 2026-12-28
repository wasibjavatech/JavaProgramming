package loops.For;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        int digits = Integer.toString(n).length();
        long sum = 0;
        for (int value = n; value > 0; value /= 10) {
            int digit = value % 10;
            long power = 1;
            for (int i = 0; i < digits; i++) {
                power *= digit;
            }
            sum += power;
        }
        System.out.println(sum == n ? "Armstrong Number" : "Not an Armstrong Number");
    }
}
