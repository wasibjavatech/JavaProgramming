package loops.For;
import java.util.*;
public class NtoOne {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("=========================================");
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        System.out.println("=========================================");
        for(;n>0;n--){
            System.out.println(n);
            
        }
        System.out.println("=========================================");
        r.close();
    }
    
}
