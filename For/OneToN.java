package loops.For;
import java.util.*;
public class OneToN {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        for(long i=1;i<=n;i++){
            System.out.println(i);
        }
        r.close();
    }
    
}
