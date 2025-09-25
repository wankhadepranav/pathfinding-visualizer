import java.math.*;
import java.io.*;
import java.util.*;

public class calci {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("SELECT THE OPERARTION:\n "+
        "1.addition\n"+
        "2.subtraction\n"+
        "3.multiplication");

        int operation =sc.nextInt();
        if(operation!=1 && operation!=2 && operation!=3){
            System.out.println("Invalid Input");
        }else{
            System.out.println("enter the first number:");
             int a=sc.nextInt();
            System.out.println("enter second number:");
             int b=sc.nextInt();

             if(operation==1){
                System.out.print(a+b);
             }else if(operation==2){
                System.out.print(a-b);

             }else if(operation==3){
                System.out.print(a*b);
             }
             }

            
            }
        
    
}