package loops.DoWhile;

import java.util.Scanner;

public class NtoOne {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long i = n;
        if (n > 0) {
            do {
                System.out.println(i);
                i--;
            } while (i > 0);
        }
    }
}
