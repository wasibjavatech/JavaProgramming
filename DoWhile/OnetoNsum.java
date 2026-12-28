package loops.DoWhile;
import java.util.*;
public class OnetoNsum {
    public static void main(String[] args) {
    Scanner r=new Scanner(System.in);
    System.out.print("Enter Your Number : ");
    int n=r.nextInt();
    long sum=0;
    if (n > 0) do{
        sum=sum+n;
        n--;

    }while(n>0);
    System.out.println("Sum is : "+sum);
    r.close();
    }
}
