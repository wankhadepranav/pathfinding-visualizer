import java.io.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;


class al9{

     public static void main(String[] args) {
        ArrayList<String> al=new ArrayList<>();

        al.add("gfg");
        al.add("ide");
        al.add("courses");

        Iterator it =al. iterator();
        while (it.hasNext()){
            System.out.println(it.next()+" ");
        }
     }
}