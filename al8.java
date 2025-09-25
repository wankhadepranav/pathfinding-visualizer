//Removing Items during Traversal


import java.io.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

class al8{
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();

        al.add(10);
        al.add(20);
        al.add(5);
        al.add(30);

        Iterator it=al.iterator();
        while(it.hasNext()){
            int x=(Integer)it.next();

            if(x<10)
            it.remove();
            else
            System.out.println(x);
            
            
        }

        
    }
}
