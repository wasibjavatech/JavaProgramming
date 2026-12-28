package loops.For;
import java.util.*;
public class CountEvenAndNumbers {
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        int original=n;
        int countEven=0;
        int countOdd=0;
        for(long i=1;i<=n;i++){
            if(i%2==0){
                countEven+=1;
            }else{
                countOdd+=1;
            }
        }
        System.out.println("Total Even Numbers between 1 to "+original+" is : "+countEven);
        System.out.println("Total Odd Numbers between 1 to "+original+" is : "+countOdd);

        r.close();
    }
    
}
