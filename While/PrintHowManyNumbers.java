package loops.While;
import java.util.*;
class PrintHowManyNumbers{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.println("Enter Your Number : ");
        int n=r.nextInt();
        int count = n == 0 ? 1 : 0;
        while(n != 0){
            count=count+1;
            n=n/10;
        }
        System.out.println("No. Of Digits : "+ count);


        r.close();
    }
}