package loops.While;
import java.util.*;
public class PrintLastNum {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        int lastnumber=Math.abs(n%10);
        System.out.println("Last Number is : "+lastnumber);


        r.close();
    }
    
}
