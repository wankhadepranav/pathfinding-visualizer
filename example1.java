import java.util.*;
public class example1 {

    public static int largest(int[]arr)
     {
        int i;
        int max = arr[0];
        for (i=1;i<arr.length;i++)
        if(arr[i]>max)
            max=arr[i];
            return max;
        }
        public static void main(String[] args){
            int arr[]={10,324,45,90,9809};
            System.out.println("Largest in given arry is"+largest(arr));
    }
}