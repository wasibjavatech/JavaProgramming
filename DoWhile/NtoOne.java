package loops.DoWhile;
import java.util.*;
public class NtoOne {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        do{
            System.out.println(n);
            n--;

        }while(n>0);
        r.close();
    }
    
}
