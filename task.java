//sum of array element
import java.io.*;
import java.util.*;
import java.math.*;


class task{
   
    static int arr[]={3,5,6,4,2};
    //method for sum of elment in an array
    static int sum()
{

    int sum=0;
    int i;

    for(i=0;i<arr.length;i++)
    sum += arr[i];
    return sum;
}
public static void main(String[] args) {
    System.out.println("Sum of given array is"  + sum());
  }
}