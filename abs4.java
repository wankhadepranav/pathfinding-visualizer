import java.io.*;
import java.util.*;
import java.math.*;



abstract class Person {

    public abstract void  eat();
    public abstract  void exercise ();
   
}

 class Athlete extends Person{ 

    public    void eat(){
        System.out.println("food");
    }
    public    void exercise(){
       System.out.println("yoga");
    }


}

class LazyPerson  extends Person{

    public void eat(){
    System.out.println("no food");
    }
    public void exercise(){
        System.out.println("no ");
        }

}


public class abs4{
    public static void main(String[] args) {
        Person p1=new Athlete();
        p1.eat();
        p1.exercise();
        Person p2=new LazyPerson();
        p2.eat();
        p2.exercise();


    }
}