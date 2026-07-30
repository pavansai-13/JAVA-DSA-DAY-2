import java.util.*;
public class Strong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int sum=0;
        while(temp!=0){
         int digit=temp%10;
         int fact=1;
         for(int i=0;i<=digit;i++){
            fact=fact*i;
         }
         sum=sum+fact;
         temp=temp/10;
        }
        if (sum==n) {
            System.out.println("it is a strong number");
        }else{
            System.out.println("it is  not a strong number");
        }
    }
}
