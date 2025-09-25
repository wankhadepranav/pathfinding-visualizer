import java.io.*;
import java.util.*;
import java.math.*;


interface A{
 int age =10;
 void display();
 void show();
}

class testClass implements A{
    public void display(){
        System.out.println("Geek");
    }
    public void show(){
        System.out.println("for Geek");
    }

}

public class inter{
    public static void main(String[] args) {
            testClass t=new testClass();
            t.display();
            t.show();
            System.out.println("age");

    }
}

