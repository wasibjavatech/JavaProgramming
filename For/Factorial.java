package loops.For;
import java.util.*;
public class Factorial{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int original=n;
        int fact=1;
        for(fact=1;n>0;n--){
           fact=fact*n;
            }
        System.out.println("Factorial of "+original+" is : "+fact);
        r.close();
    }
    
}
