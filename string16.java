//by sorting 
import java.io.*;
import java .util.*;
public class string16 {

    static  boolean areAnagram(String s1,String s2){
        if(s1.length()!=s2.length()){
            return false;}
            else{
            char a1[]=s1.toCharArray();
            Arrays.sort(a1);
            s1=new String(a1);

            char a2[]=s1.toCharArray();
            Arrays.sort(a2);
            s2=new String(a2);
            return s1.equals(s2);
        }
        
    }
    public static void main(String[]args){
        String s1="abcd";
        String s2="bcda";
        System.out.println(areAnagram(s1,s2));
    }
}
