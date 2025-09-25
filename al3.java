import java.io.*;
import java.util.*;
import java.math.*;


class al3{
    public static void main(String[] args) {
        

        ArrayList<String> al= new ArrayList<>();
        al.add("Geeks");
        al.add("Geeks");
        al.add(1,"for");

        System.out.println("Initial ArrayList"+al);
        al.remove(1);

        System.out.println("After the Index Removal"+al );
        al.remove("Geeks");

        System.out.println("After the Object Removal"+al);
        



    }
}