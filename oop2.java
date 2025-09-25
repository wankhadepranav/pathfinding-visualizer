import java.util.*;
import java.io.*;
import java.math.*;

/**
 * oop2
 */
 class point{
    int x,y;
     point(int a,int b){
        x=a;
        y=b;
     }
     void print()
     {
      System .out.println("x="+x+",y="+y);
     }

}
public class oop2{
    public static void main(String[] args) {
        {
            point p=new point(10,20);
            p.print();
        }
    }
}
