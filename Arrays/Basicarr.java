package Arrays;
import java.util.*;
public class Basicarr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  size of an array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println("Array elements");
        for(int a:arr){
            System.out.print(a+" ");
        }
        sc.close();
        
    }
}
