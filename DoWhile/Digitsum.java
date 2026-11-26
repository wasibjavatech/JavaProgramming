package loops.DoWhile;
import java.util.*;
public class Digitsum{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Any Number : ");
        int n=r.nextInt();
        int sum=0;
        do{
            int digit=n%10;
            sum=sum+digit;
            n=n/10;

        }while(n>0);
        System.out.println("Sum of Digit is : "+sum);
        r.close();
    }
    
}
