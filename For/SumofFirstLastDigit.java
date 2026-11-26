package loops.For;
import java.util.*;
public class SumofFirstLastDigit{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int original=n;
        int lastn=n%10;
        int firstn=0;
        for( ; n>0;n=n/10){
            firstn=n%10;
        }
        System.out.println("The first Digit of "+original +" is "+firstn);
        System.out.println("The Last Digit of "+original +" is "+lastn);
        System.out.println("==============================================");
        System.out.println("Sum of First & Last Digit is : "+(firstn+lastn));
        System.out.println("==============================================");
        r.close();
    }
    
}
