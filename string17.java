import java.util.*;
import java.io.*;

public class string17 {

    public static final int  CHAR=256;
    static boolean areAnagram(String s1,String s2){
        int n;
        if(s1.length()!=s2.length()){
            return false;
        int count[]=new int[CHAR];
        for(int i=0;i<n;i++){
            count[s1.charAt(i)]++;
            count[s2.charAt(i)]--;
        }
        for(int i=0;i<256;i++){
            if( count[i]!=0){
                return false;
            }
            return true;
        }
    
        public static void main(String[]args){
            String s1="abaca";
            String s2="acbaa";
            System.out.println(areAnagram(s1,s2));
        }
        
    
    }
