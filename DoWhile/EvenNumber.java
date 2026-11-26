package loops.DoWhile;
import java.util.*;
public class EvenNumber {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Any Number : ");
        int n=r.nextInt();
        int i=2;
        do{
            System.out.println(n);
            i=i+2;

        }while(i<=n);
        r.close();
    }
    
}
