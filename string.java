import java.util.*;
import java.io.*;

public class string {

    public static void main(String[]args){
        String str="geeks";
        System.out.println(str.length());
        System.out.println (str.charAt(3));
        System.out.println(str.substring(2)); // Return the substring from the 
        // ith  index character 
        // to end of string 
        System.out.println(str.substring(2,5));// Returns the substring from i to j-1 index. 
    }
}