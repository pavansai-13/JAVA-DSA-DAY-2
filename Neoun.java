
import java.util.*;
public class Neoun {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int n=sc.nextInt();
         int sq=n*n;
         int sum=0;
         while(sq!=0){
             int rev=sq%10;
             sum=sum+rev;
             sq=sq/10;
         }
         if(n==sum){
            System.out.println("it is a neon number");
         }else{
            System.out.println("it is  not a neon number");
         }
    }
}
