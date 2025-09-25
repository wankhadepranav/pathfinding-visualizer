import java.util.*;
public class example3 {

    
        
    public static int sum(int[]arr) 
    {
        int sum=0;
        int i;
        for(i=0;i<arr.length;i++){
            sum+=arr[i];
            return sum;

        }
      public static void main(String[] args){
        int arr[]={2,5,7,8};
        System.out.println("Sum of the given array is"+sum(arr));
      }
    
        
    }

