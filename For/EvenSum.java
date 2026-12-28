package loops.For;
import java.util.*;
public class EvenSum {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("=========================================");
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        long sum=0;
        System.out.println("=========================================");
        for(long i=2;i<=n;i=i+2){
            sum=sum+i;
        }
        System.out.println("Sum of Even Numbers : "+sum);
        System.out.println("=========================================");
        r.close();
    }
    
}
