// concat() method of String in Java

import java.io.*;
public class string7 {

    public static void main(String[] args) {
       String s1="geeeks"; 
       String s2=s1;
       s1=s1.concat("for geeks");//or  s1 = s1 + "forgeeks";
       System.out.println(s1);
       System.out.println(s1==s2);// o/p will false because it store  s1 first data in it.
    }
}