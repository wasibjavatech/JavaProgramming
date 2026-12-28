package loops.For;
import java.util.*;
public class PrimeNumber{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("=========================================");
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        for (long candidate = 2; candidate <= n; candidate++) {
            boolean prime = true;
            for (long factor = 2; factor <= candidate / factor; factor++) {
                if (candidate % factor == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) System.out.println(candidate);
        }
        r.close();
    }
}
