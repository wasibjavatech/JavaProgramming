package loops.DoWhile;
import java.util.*;
public class OnetoN {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter your number : ");
        int n=r.nextInt();
        int i=1;
        do{
            System.out.println(i);
            i++;

        }while(i<=n);
     
        r.close();
    }
}
