import java.io.*;
import java.util.*;
import java.math.*;


class al4{
    public static void main(String[] args) {
        
        ArrayList<String> al=new ArrayList<>();
         
        al.add("Geeks");
        al.add("Geeks");
        al.add(1,"for");

        for (int i=0; i< al.size(); i++){

            System.out.print(al.get(i)+ " ");

        }

        System.out.println();
        for (String str: al) 
        System.out.println(str + ""); 


    }
}