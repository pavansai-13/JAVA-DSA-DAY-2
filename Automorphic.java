import java.util.*;
public class Automorphic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int n=sc.nextInt();
         int sq=n*n;
         String num=String.valueOf(sq);
         String n1=String.valueOf(n);
         if(num.endsWith(n1)){
            System.out.println("it is a automorphic number");
         }else{
             System.out.println("it is not a automorphic number");
         }
    }
}
