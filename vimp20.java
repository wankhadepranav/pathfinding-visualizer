//Pascal’s Triangle

import java.io.*;
import java.util.*;
import java.math.*;

public class vimp20 {

    public static void printPattern(int n){
        int i,j,k;
        for(i=1;i<=n;i++){
            for(j=0;j<n-i;j++){
                System.out.print(" ");
            }
            int x=1;
            for(k=1;k<=i;k++){
                System.out.print(x + " ");
                x=x*(i-k)/k;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n=4;
        printPattern(n);
    }
}