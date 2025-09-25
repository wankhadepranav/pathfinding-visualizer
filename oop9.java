import java.io.*;
import java.math.*;
import java.util.*;

class player{
    String name;
    int id;
    private static  int playerCount=0;
    player(String name){
        this.name=name;
        id=++playerCount;
    }
    static int getplayerCount(){
        return playerCount;
    }

}
public class oop9 {

    public static void main(String[] args) {
        System.out.println(player.getplayerCount());
        player p1=new player("abc");
        System.out.println(player.getplayerCount());
    }
}