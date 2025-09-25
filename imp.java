import java.io.*;
import java.util.*;
import java.math.*;
 
class Employee{
    int salary=80000;

}
class Engineer extends Employee{
    int benefits=10000;

}
class imp{
    public static void main(String[] args) {
        Engineer E1=new Engineer();
        System.out.println("Salary:"+E1.salary+"\nBenifits :"+E1.benefits);
    }
}