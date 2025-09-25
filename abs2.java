import java.io.*;
import java.util.*;
import java.math.*;


abstract class Shape{
     int color ;
     int getColor(){
        return color;
     }
     Shape  (int c){color=c;}
      abstract double getArea();

}

class Square extends Shape {
    double side;
    int color;
    
    Square(int c,double s){
        super(c);
        side=s;

    }
    double getArea(){
        return side*side;
    }


}
class abs2{
    public static void main(String[] args) {
         Shape s=new Square(5, 10.0);
         System.out.println("s.getArea()");
    }
}

