package loops.DoWhile;

import java.util.Scanner;

public class PrimeNumber {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n < 4) return true;

        int i = 2;
        do {
            if (n % i == 0) return false;
            i++;
        } while (i <= n / i);
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        System.out.println(isPrime(input.nextInt()) ? "Prime Number" : "Not Prime");
        input.close();
    }
}
