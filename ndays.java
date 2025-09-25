import java.io.*;
import java.math.*;
import java.util.*;


public class ndays {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        int n=sc.nextInt();
        int x=n%7;//7 days are in a week
        int ans=d-x;

        if(ans>0){

            System.out.println(ans);
        }

        else{
            System.out.print(ans+7);

        }    
        }
    }

