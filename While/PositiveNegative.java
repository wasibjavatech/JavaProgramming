package loops.While;
import java.util.*;
class PositiveNegative{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        System.out.print("Enter number : ");
        int n=r.nextInt();
        if(n>0){
               while(n>0){
                System.out.println(n);
                n--;
               }
        }else{
            while(n<0){
                System.out.println(n);
                n++;
            }

        }
        r.close();
    }
    
}
