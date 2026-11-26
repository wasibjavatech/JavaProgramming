package loops.DoWhile;
import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        int rev=0;
        do{
           int digit=n%10;
           rev=rev*10+digit;
           n=n/10;
        }while(n>0);
        System.out.println("Revere is : "+rev);

        r.close();
    }    
}
