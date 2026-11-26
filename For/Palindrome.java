package loops.For;
import java.util.*;
public class Palindrome{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int original=n;
        int rev=0;
        for( ; n>0;n=n/10){
            int digit=n%10;
            rev=rev*10+digit;
            
        }
        System.out.println("Reverse Number Of  "+original+" is : "+rev);
        if(original==rev){
            System.out.println("Palindrome Number : ");
        }else{
            System.out.println("Not a Palindrome Number ....!");
        }
        r.close();
    }
    
}
