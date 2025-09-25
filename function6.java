import java.math.*;
import java.io.*;
import java.util.*;

public class function6 {

    public static void main(String[] args) {
        
        Point p =new Point();
        p.x=5;p.y=10;
        fun(p);

        System.out.println(p.x+" "+p.y);

    }
    public static void fun(Point p)
    {
        p=new Point();
        p.x=10; p.y=10;
}
}