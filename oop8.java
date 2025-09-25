import java.io.*;
import java.util.*;
import java.math.*;

class player{
    String name;
    int id;
    static int playerCount=0;
    player(String name){
        this.name=name;
        id=++playerCount;
    }
    void printDetails(){
        System.out.println(id+" "+name);
    }
}
public class oop8 {

    public static void main(String[] args) {
        player p1=new player("xyz");
        player p2=new player("abc");
        System.out.println(player.playerCount);
        System.out.println(p1.playerCount);
    }
}
