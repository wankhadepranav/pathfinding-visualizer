//for-Each loop

import java.io.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

class al10{
    public static void main(String[] args) {
        ArrayList<String> al=new ArrayList<String>();

        al.add("gfg");
        al.add("ide");
        al.add("course");

        for(String s:al){
            System.out.println(s);
        }
    }
}