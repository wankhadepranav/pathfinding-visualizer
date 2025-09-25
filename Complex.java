import java.util.*;
import java.math.*;
import java.io.*;


class Complex    //This code defines a class named Complex, which represents complex numbers. A complex number has a real part and an imaginary part.
   {
        int  real,imag;
        void print()//This method prints the complex number in the form "real +i imaginary".
        {
            System.out.println(real+" +i"+imag);
        }
        complex(int r,int i)
        {//This constructor initializes the complex number with the provided real part r and imaginary part i.
            real=r;
            imag=i;
        }
        void add(complex c){//This method adds another complex number (passed as an argument C) to the current complex number. It updates the real and imaginary parts of the current object.
            real+=c.real;
            imag+=c.imag;
        }
    }
     public class Gfg{
        public static void main(String[] args) {
            complex c1= new complex(10, 20);
            c1.print();
            complex c2=new complex(20, 30);
            c1.add(c2);
            c1.print();
        }
    }
