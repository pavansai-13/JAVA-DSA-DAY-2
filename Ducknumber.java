import java.util.*;
public class Ducknumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int n=sc.nextInt();
         String res=String.valueOf(n);
        if(res.contains("0")&& res.charAt(0)!=0){
            System.out.println("it is a duck number");
         }else{
             System.out.println("it is not  a duck number");
         }
    }
}
