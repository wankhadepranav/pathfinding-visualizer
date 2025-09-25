import java.io.*;
import java.util.*;
import java.math.*;

interface Resizable {

   

    void resizeWidth(int width);
    void resizeHeight(int height);

}
class Rectangle implements Resizable{

    private int width;
    private int height;
   
    public Rectangle (int width,int height ){
        this.width=width;
        this.height=height;
    }

    public void resizeWidth(int width){
        this.width=width;

    }
    public void resizeHeight(int height){
        this.height=height;
    }
    public void printSize(){
        System.out.println("Width:"+width+",Height:"+height);
    }
}

public class inter3{
    public static void main(String[] args) {
        Rectangle r=new Rectangle(100,202);
       r.printSize();
       r.resizeWidth(2);
       r.resizeHeight(3);
       r.printSize();
       

    }
} 
