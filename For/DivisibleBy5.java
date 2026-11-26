package loops.For;
import java.util.*;
public class DivisibleBy5{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        int count=0;
        for(int i=5;i<=n;i=i+5){
            count=count+1;
        }
        System.out.println("the number is divible by 5 ,  "+count+" times.");
        r.close();
    }
    
}
