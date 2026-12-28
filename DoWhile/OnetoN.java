package loops.DoWhile;

import java.util.Scanner;

public class OnetoN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long i = 1;
        if (i <= n) {
            do {
                System.out.println(i);
                i++;
            } while (i <= n);
        }
    }
}
