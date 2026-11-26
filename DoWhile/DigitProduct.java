package loops.DoWhile;
import java.util.*;
public class DigitProduct{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Any Number : ");
        int n=r.nextInt();
        int Product=1;
        do{
            int digit=n%10;
            Product=Product*digit;
            n=n/10;

        }while(n>0);
        System.out.println("Product of Digit is : "+Product);
        r.close();
    }
    
}
