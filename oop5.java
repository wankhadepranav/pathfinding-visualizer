import java.io.*;
import java.util.*;
import java.math.*;

class point{
    int x,y;
    point(int x,int y){
        this.x=y;
        this.y=x;
    }
  point setX(int x){
        this.x=x;
        return this;
    }
  point setY(int y){
        this.y=y;
        return this;
    }

}
public class oop5 {

    public static void main(String[] args) {
        point p1=new point(10, 20);
        point p2=new point(20, 30);
        p1.setX(2).setY(3);
    }
}