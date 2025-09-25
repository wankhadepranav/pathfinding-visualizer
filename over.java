import java.io.*;
import java.util.*;
import java.math.*;


class Parent{
    void fun(){
        System.out.println("Paent's fun");}

    
} class Child extends Parent{
    void fun(){
        super.fun();
        System.out.println("Child's fun");
    }
}
class over{
    public static void main(String[] args) {
        Parent p=new Parent();
        p.fun();
        Child c=new Child();
        c.fun();

    }
}