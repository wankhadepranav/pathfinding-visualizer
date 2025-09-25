import java.io.*;
import java.util.*;
import java.math.*;



class Parent {
    void fun(){
        System.out.println("Parent's fun");
    }
}
class Child extends Parent{
    void fun(){
        System.out.println("Child's fun");
    }
}

class GranDChild extends Child{
    void fun(){
        System.out.println("GrandChild's fun");
    }
}
public class overriding{
    public static void main(String[] args) {
        Parent p1=new Child();
        Parent p2=new GranDChild();
        p1.fun();
        p2.fun();
    }
}