package loops.For;
import java.util.*;
public class DivisibleBy5{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int count=0;
        for(long i=5;i<=n;i=i+5){
            count=count+1;
        }
        System.out.println("Multiples of 5 up to the input occur  "+count+" times.");
        r.close();
    }
    
}
