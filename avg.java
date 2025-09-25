import java.io.*;
import java.util.*;

public class avg{
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int []a=new int[n];
        for(int i=0;i<a.length;i++){
            a[i]=s.new int[n];

        } 
        System.out.print(average(a));
    }
}
public static double average(int[] a){
    int sum=0;
    for(int i=0;i<a.length;i++){
        sum+=a[i];
    }
    double avg=(double)sum/a.length;
    return avg;
}