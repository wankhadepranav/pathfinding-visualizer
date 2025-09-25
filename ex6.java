import java.util.*;
import java.io.*;
import java.util.*;
public class ex6 {

    public static void main(String[] args) {
        int m=4;
        int arr[][]=new int[m][];
        for(int i=0;i<arr.length;i++){
            arr[i]=new int[i+1];
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=i;
                System.out.println(arr[i][j]+" ");
                
            }
        }
    }
}