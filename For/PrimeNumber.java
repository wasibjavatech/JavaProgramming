package loops.For;
import java.util.*;
public class PrimeNumber{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("=========================================");
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        for(int i=1;i<=n;i++){
            int count=0;
        for(int j=1;j<=i;j++){
            if(i%j==0){
                count++;

            }
            }
            if(count==2){
                System.out.println(i);
        }
    }
        System.out.println("=========================================");
        r.close();
    }
    
}
