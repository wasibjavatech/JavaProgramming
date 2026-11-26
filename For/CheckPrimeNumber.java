package loops.For;
import java.util.*;
public class CheckPrimeNumber{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("=========================================");
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("Prime Number...!");
        }else{
            System.out.println("Not Prime ");
        }
        System.out.println("=========================================");
        r.close();
    }
    
}
