import java.io.*;
import java.util.*;
import java.math.*;

interface  Animal{
     
    
    void bark();
        
}
class Dog implements Animal{
    public void bark(){
        System.out.println("Dog is barking");
    }
}

public class inter4{
    public static void main(String[] args) {
        Dog dog=new Dog();
        dog.bark();
    }
}