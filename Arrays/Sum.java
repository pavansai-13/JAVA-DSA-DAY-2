package Arrays;
import java.util.*;
public class Sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  size of an array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        int sum=0;
        for(int i=0;i<n;i++){
             sum=sum+arr[i];
        }
        System.out.println("Array elements");
        for(int a:arr){
            System.out.print(a+" ");
           
        }
        System.out.println("");
        sc.nextLine(); System.out.println(sum);
        double avg=sum/n;
        System.out.println(avg);
        sc.close();
        
    }
}
