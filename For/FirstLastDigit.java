package loops.For;
import java.util.*;
public class FirstLastDigit{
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
        r.close();
    }
    
}
