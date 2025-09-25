import java.util.*;
public class function7 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("firstDigit n:" + firstDigit(n));
    }
    public static int firstDigit(int n){

        double power=Math.log10(n);
        int p=(int)power;
        int a=(int)Math.pow(10, p);
        int ans=n/a;
        return ans;
    }
}