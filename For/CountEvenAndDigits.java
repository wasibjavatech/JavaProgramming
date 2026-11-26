package loops.For;
import java.util.*;
public class CountEvenAndDigits{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        int countEven=0;
        int countOdd=0;
        for( ;n>0;n/=10){
            int digit=n%10;
            if(digit%2==0){
                countEven++;
            }else{
                countOdd++;
            }
            
        }
        System.out.println("Total Even digits is : "+countEven);
        System.out.println("Total Odd digits is : "+countOdd);

        r.close();
    }
    
}
