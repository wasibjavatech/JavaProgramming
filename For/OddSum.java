package loops.For;
import java.util.*;
public class OddSum {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("=========================================");
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int sum=0;
        System.out.println("=========================================");
        for(int i=1;i<=n;i=i+2){
            sum=sum+i;
        }
        System.out.println("Sum of Odd Numbers : "+sum);
        System.out.println("=========================================");
        r.close();
    }
    
}
