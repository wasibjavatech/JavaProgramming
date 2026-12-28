package loops.While;
import java.util.*;
public class firstn {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        int first=0;
        while(n != 0){
            first=Math.abs(n%10);
            n=n/10;
        }
        System.out.println(first);
        r.close();

    }
}
