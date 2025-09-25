import java.util.*;

public class function8 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("printFirst n:"+printFirst(n));

    }
    public static int printFirst(int n){
        while(n>10){
            n=n/10;
        }
        return n;
    }
}