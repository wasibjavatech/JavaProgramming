package loops.DoWhile;
import java.util.*;
public class FirstLastSum {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        int First=0;
        int Last=n%10;
        do{
            First=n%10;
            n=n/10;


        }while(n>0);
        System.out.println("==============================================================");
        System.out.println("First Digit is : "+First);
        System.out.println("Last Digit is : "+Last);
        System.out.println("Sum Of First And Last Digit is : "+(First+Last));
        System.out.println("==============================================================");
        r.close();
    }
    
}
