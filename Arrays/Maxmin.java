package Arrays;

import java.util.Scanner;

public class Maxmin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  size of an array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
         for(int i=0;i<n;i++){
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println(max+"   "+min);
       
        sc.close();
        
    }
}
