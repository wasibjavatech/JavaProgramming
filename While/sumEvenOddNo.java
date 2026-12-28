package loops.While;
import java.util.*;
class sumEvenOddNo{
    public static void main(String [] args){
       Scanner r=new Scanner(System.in);
       System.out.print("Enter Your No : ");
       int n=r.nextInt();
       long sum1=0,sum2=0;
       while(n>0){
        if(n%2==0){
            sum1=sum1+n;
        }else{
            sum2=sum2+n;
        }
        n--;
       }
       System.out.println("Sum of All Even No. : "+sum1);
       System.out.println("Sum of All Odd No. : "+sum2);
       r.close();

    }
}