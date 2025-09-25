import java.io.*;
import java .util.*;
public class string11 {
public static void patSearch(String txt,String pat){
    int pos =txt.indexOf(pat);
    while(pos>=0){
        System.out.print(pos + " ");
        pos=txt.indexOf(pat,pos+1);
    }
}
public static void main(String args[]){
    String txt="geeks for geeks";
    String pat="geeks";
    patSearch(txt, pat);
}
    
}
    
