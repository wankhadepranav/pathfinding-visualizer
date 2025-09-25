import java.util.*;
public class factorial1{

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int i=1;
        while(n>0){
        i=i*n;
        n--;
        }
        System.out.println(i);
        

    }
}