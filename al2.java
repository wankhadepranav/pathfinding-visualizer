import java.util.*;
import java.io.*;
import java.math.*;


class al2{

   public static void main(String[] args) {
    ArrayList<Integer>al=new ArrayList<>();
    al.add(10);
    al.add(20);
    al.add(30);
    al.add(40);

    System.out.println(al.get(1));
    al.set(3, 20);
    System.out.println(al.get(2));

    System.out.println(al.indexOf(3));
    System.out.println(al.lastIndexOf(10));
    System.out.println(al.indexOf(10));
    System.out.println(al.get(3));
    al.clear();
    System.out.println(al.isEmpty());
   }
}