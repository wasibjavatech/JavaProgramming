package loops.While;
import java.util.*;

public class FirstLast {
public static void main(String[] args) {
    Scanner r=new Scanner(System.in);
    System.out.print("Enetr Your Number : ");
    int n=r.nextInt();
    int firstn=0;
    int lastn=n%10;
    while(n>0){
        firstn=n%10;
        n=n/10;
    }
    System.out.println("First Number is : "+firstn);
    System.out.println("Last Number is : "+lastn);
    System.out.println("Sum Of 1st & Last Number is :  "+(firstn+lastn));
    r.close();
}
    
}
