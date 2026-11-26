package loops.For;
import java.util.*;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner r = new Scanner(System.in);

        System.out.print("Enter Your Number : ");
        int n = r.nextInt();

        int original = n;
        int sum = 0;

        for (; n > 0; n /= 10) {
            int digit = n % 10;
            sum = sum + (int)Math.pow(digit, 3);
        }

        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        r.close();
    }
}