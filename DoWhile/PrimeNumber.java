package loops.DoWhile;
import java.util.*;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("ENter Any Value : ");
        int n=r.nextInt();
        int i=2;
        if(i<=1){
            System.out.println("NotPrime..!");
        }else{
            do{
                if(n%i==0){
                    break;
                }
                i++;

            }while(i<n);

            if(i==n){
                System.out.println("Prime Number..!");
            }else{
                System.out.println("Not Prime...!");
            }
        }
         
        r.close();
    }
}
