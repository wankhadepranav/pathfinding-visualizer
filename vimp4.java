//number increasing reverse Pyramid pattern
import java.io.*;
import java.math.*;
import java.util.*;

public class vimp4
{
    public static void printPattern(int n)
    {
        int i,j;
        for(i=n;i>=1;i--)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public static void main(String args[])
  {
    int n=6;
    printPattern(n);
  }
}