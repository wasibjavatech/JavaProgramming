package loops.For;
import java.util.*;
public class DigitSum{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int original=n;
        int count=0;
        for( ; n>0;n=n/10){
            int digit=n%10;
           count=count+digit;
            
        }
        System.out.println("Digit Sum for "+original+" is : "+count);
        r.close();
    }
    
}
