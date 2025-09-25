import java.math.*;
import java.io.*;
import java.util.*;

public class argument {

    public static void main(String[] args) {
        if(args.length>0){
        System.out.println("argumrnts are");
            for(String x:args)
              System.out.println(x +" ");
        }
        else{
            System.out.println("no arguments");
        }

        }
    }
