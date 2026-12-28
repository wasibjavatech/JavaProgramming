package loops.DoWhile;

import java.util.Scanner;

public class EvenNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = input.nextInt();
        input.close();

        long i = 2;
        if (i <= n) {
            do {
                System.out.println(i);
                i += 2;
            } while (i <= n);
        }
    }
}
