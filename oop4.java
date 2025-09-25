
//"this" reference

import java.util.*;
import java.io.*;
import java.math.*;

class point{
    int x,y;
    point(int x,int y){
        this.x=y;
        this.y=x;
    }
    void print(){
        System.out.println(x+" "+y);
    }

}
public class oop4 {

    
    public static void main(String[] args) {
        point p1=new point(10, 20);
        point p2=new point(15, 30);
    }
}