package loops.For;
import java.util.*;
public class DivisibleByBoth3and5{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int count=0;
        for(long i=1;i<=n;i++){
            if(i%3==0 && i%5==0){
                count=count+1;
            }
            
        }
        System.out.println("Multiples of 15 up to the input occur "+count+" times.");
        r.close();
    }
    
}
