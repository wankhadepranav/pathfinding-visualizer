import java.io.*;
import java .util.*;
import java.math.*;


class vimp11{
    public static void printPattern(int n) {
        int i,j;
        int  num;
        for(i=1;i<=n;i++){
            for(j=1;j<=n;j++){
                System.out.print("*");
            }

        //    for(i=1;i<=j;i++){
        //     System.out.print(" ");
        //    }
           System.err.println();
        }
    }
        public static void main(String []args){
          int n=7;
          printPattern(n);
        }
        
    
}