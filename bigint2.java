import java.math.BigInteger;
import java.util.*;

public class bigint2 {

    public static BigInteger fib(int n){
        BigInteger a=new BigInteger("1");
        BigInteger b=new BigInteger("1");
        BigInteger c=new BigInteger("0");
        for(int j=2;j<=n;j++)
     {
         c=a.add(b);
         a=b;
         b=c; 
     }  
     return b;


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- > 0){
            int n=sc.nextInt();
        }
    }
}

