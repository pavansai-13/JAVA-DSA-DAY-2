import java.util.*;
public class Evil {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int n=sc.nextInt();
         int temp=n;
         int count=0;
         while(temp!=0){
            if(temp%2==1){
                count++;
            }
            temp=temp/2;
         }
         if(count%2==0){
            System.out.println("it is a evil number");
         }else{
             System.out.println("it is not  a evil number");
         }
    }
}
