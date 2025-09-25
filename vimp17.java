//Hollow Triangle Pattern


import java.io.*;
import java.util.*;
import java.math.*;

public class vimp17{
    public static void printPattern(int n){

        int i,j,k;
        for(i=n;i>=1;i--){
            for(j=i;j<n;j++){
                System.out.print(" ");
            }
            for(k=1;k<=(2*i-1);k++){
                if(k==1||i==n||k==(2*i-1)){     
                    
 //Second Inner Loop (for k = 1; k <= (2 * i - 1); k++):
//This loop prints the actual characters (* or space) in each row.
//The condition (2 * i - 1) ensures the correct number of characters in each row, making it wider at the top and narrower at the bottom.
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println("");
        }
    }
    public static void main(String args[]){
        int n=6;
        printPattern(n);
    }
}


































