package loops.For;
import java.util.*;
public class NumberSum {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        long sum=0;
        for(long i=1;i<=n;i++){
            sum=sum+i;
        }
        System.out.println("Sum of Numbers is : "+sum);
        r.close();
    }
    
}
