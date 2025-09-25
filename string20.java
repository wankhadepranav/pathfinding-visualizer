//decimal to binary

import java .io.*;
import java .util.*;

public class string20 {

    public static void decToBin(int n){
        String s=" ";
        while(n>0){
            s=(n%2)+s;
            n=n/2;
        }
        System.out.println(s);

    }
    public static void main(String[] args) {
     int n=28;
     System.out.println();
     decToBin(n);
        
    }
}