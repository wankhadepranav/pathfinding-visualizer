import java.io.*;
import java.math.*;
import java.util.*;

abstract class Animal{
    public abstract void sound();
        
}

class Lion extends Animal{
    public void  sound(){
        System.out.println("Lions Roars");
    }
}

class Tiger extends Animal{
    public void  sound(){
        System.out.println("Tiger grawls");
    }
}

public class abs3{
    public static void main(String[] args) {
        Animal lion =new Lion();
        lion.sound();
        Animal tiger=new Tiger();
        tiger.sound();
    }
}