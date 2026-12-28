package loops.DoWhile;
import java.util.*;
public class Table {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("=====================================================");
        System.out.print("Enter Your Number : ");
        int n=r.nextInt();
        System.out.println("=====================================================");
        int i=1;
        do{
            System.out.println(n+"*"+i+" = "+((long) n * i));
            i++;

        }while(i<=10);
        System.out.println("=====================================================");
        r.close();
    }
}
