package loops.For;
import java.util.*;
public class DigitCount{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
           count=count+1;
           n=n/10;
            
        }
        System.out.println("Digit in Number is : "+count);
        r.close();
    }
    
}
