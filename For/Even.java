package loops.For;
import java.util.*;
public class Even {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("=========================================");
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        System.out.println("=========================================");
        for(long i=2;i<=n;i=i+2){
            System.out.println(i);
            
        }
        System.out.println("=========================================");
        r.close();
    }
    
}
