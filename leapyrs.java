import java.math.*;
import java.io.*;
import java.util.*;

public class leapyrs {

    public static void main(String[] args) {
        System.out.println("enter the number");
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        if(year%4==0 && year%100!=0){
            System.out.println("it is leap year");}
            else if(year%400==0){
                System.out.println("it is leap year");
            }
            else{
            System.out.println();
        }
    }
}