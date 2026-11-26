package loops.DoWhile;
import java.util.*;
public class EvenOddDigitCounts{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        int digitE=0;
        int digitO=0;
        do{
            int digit=n%10;
            if(digit%2==0){
                digitE=digitE+1;
            }else{
                digitO=digitO+1;
            }
            n/=10;
        }while(n>0);
        System.out.println("==============================================================");
        System.out.println("Even Digits is : "+digitE);
        System.out.println("Odd Digits is : "+digitO);
        System.out.println("==============================================================");
        r.close();
    }
    
}
