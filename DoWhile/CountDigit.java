package loops.DoWhile;
import java.util.*;
public class CountDigit {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Any Number : ");
        int n=r.nextInt();
        int count=0;
        do{
            count=count+1;
            n=n/10;

        }while(n>0);
        System.out.println("Count of Digit is : "+count);
        r.close();
    }
    
}
