import java.io.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

class al11{
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<Integer>();

        al.add(10);
        al.add(20);
        al.add(30);

        for(int i=0;i<=al.size();i++)
        {
            int x = al.get(i);
            al.set(i,x*2);
        }
        System.out.println(al);
    }
}