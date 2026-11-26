package loops.DoWhile;
import java.util.*;
public class Factorial {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        int original=n;
        int fact=1;
        if(n<=1){
            System.out.println("Factorial of "+original+" is : "+fact);
        }else{
        do{
            fact=fact*n;
            n--;

        }while(n>1);
        System.out.println("Factorial of "+original+" is : "+fact);
    }
        r.close();
    }
    
}
