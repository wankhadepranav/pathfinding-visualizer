import java.io.*;
import java.util.*;

public class string21 {

    public static void decToBin (int n){
        int[]binaryNum=new int[1000];
        int i=0;
        while (n>0){
            binaryNum[i]=n%2;
            n=n/2;
            i++;


        }
        for(int j=i-1;j>=0;j--)
        System.out.print(binaryNum[j]);


    }
    public static void main(String[] args) {
        int n=15;
        System.out.println("Decimal-"+n);
     System.out.println("Binary-");
     decToBin(n);
    }
}