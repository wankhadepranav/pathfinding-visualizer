//patten searching

import java .io.*;
import java.util.*;
public class string23 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String pat=sc.nextLine();
        for(int i=0;i<str.length()-pat.length()+1;i++){
            if(str.substring(i,i+pat.length()).equals(pat)){
                System.out.println(i+" ");
            }
        }
    }
}
