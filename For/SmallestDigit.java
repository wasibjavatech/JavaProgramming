package loops.For;
import java.util.*;
public class SmallestDigit{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int original=n;
        int Smallest=9;
        for( ; n>0;n=n/10){
            int digit=n%10;
            if(digit<Smallest){
                Smallest=digit;
            }
            
        }
        System.out.println("Smallest Digit in "+original+" is : "+Smallest);
        r.close();
    }
    
}
