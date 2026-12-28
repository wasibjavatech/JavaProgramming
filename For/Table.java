package loops.For;
import java.util.*;
public class Table  {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        for(long i=1;i<=10;i++){
            System.out.println(n+"*"+i+"="+((long) n * i));
            
        }
        r.close();
    }
    
}
