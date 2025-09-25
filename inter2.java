import java.io.*;
import java.math.*;
import java.util.*;


interface vehicle {

    void changeGear(int a);
    void speedup(int b);
    void appplyBreaks (int c);

}
class Bicycle  implements vehicle{
    int speed;
    int gear;


    public void changeGear(int newGear){
        gear=newGear;

    }

    public void speedup (int increment){
        speed= speed +increment;
    }
    
    public void appplyBreaks(int decrement){
        speed= speed-decrement;

    }

    public void printStates(){
        System.out.println("speed:"  +speed+  "gear:"  +gear);
    }
}


class Bike implements vehicle{

    int speed;
    int gear;

    public void changeGear(int newGear){
        gear=newGear;
    }

    public void speedup(int increment){
         speed= speed+increment;
    }

    public void appplyBreaks(int decrement){
        speed=speed-decrement;

    }

    public void printStates()
    {
        System.out.println("speed:"  +speed+  "gear"  +gear);
    }
}
public class inter2{
    public static void main(String[] args) {
        Bicycle b =new Bicycle();
        b.changeGear(2);
        b.speedup(3);
        b.appplyBreaks(2);

        System.out.println("Bicycle present state:");
        b.printStates();


        Bike bike=new Bike();
        bike.changeGear(2);
        bike.speedup(4);
        bike.appplyBreaks(2);

        System.out.println("Bike present state:");
        bike.printStates();
    }
}