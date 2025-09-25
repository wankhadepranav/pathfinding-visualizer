import java.math.*;
import java.io.*;
import java.math.*;

class player{
    String name;
    int id;
    static int playerCount=0;//A static integer to keep track of the total number of players created. This variable is shared among all instances of the Player class.

    player(String name){
        this.name=name;
        id=++playerCount;
    }
    void printDetails(){//This method prints the player's ID and name in the format "ID

        System.out.println(id+":"+name);
    }
}
public class oop7 {

    public static void main(String[] args) {
        player p1=new player("xyz");
        player p2=new player("abc");
        p1.printDetails();
        p2.printDetails();
    }
}