package loops.For;
import java.util.*;
public class LargestDigit{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int original=n;
        int Largest=0;
        for( ; n>0;n=n/10){
            int digit=n%10;
            if(digit>Largest){
                Largest=digit;
            }
            
        }
        System.out.println("Largest Digit in "+original+" is : "+Largest);
        r.close();
    }
    
}
