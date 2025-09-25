import java.math.*;
import java.util.*;
public class divisor {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int i=1;
    while(i<=n){
        if(n%i==0){
            System.out.print(i+" ");

        }
        i=i+1;
    }
    }
}