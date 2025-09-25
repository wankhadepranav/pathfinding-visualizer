import java.math.*;
import java.io.*;
import java.util.*;

public class funtion2 {

    public static void main(String[] args) {
        System.out.println("main begins");

        fun1();

        System.out.println("main ends");
    }
    public static void fun1(){
        System.out.println("fun1 begins");

        fun2();

        System.out.println("fun1 ends");

    }

    public static void fun2(){
        System.out.println("Inside fun2");
    }

}