//by using sorting 
import java.util.*;
public class string13 {

    public static void main(String[]args){
        String s1="abcd";
        String s2="abccb";
        System.out.println(findExtra(s1,s2));
    }
    
    public static char findExtra(String s1,String s2){
        char[] a1=s1.toCharArray();//This line converts the string s1 to a character array a1.
        Arrays.sort(a1);//This line sorts the character array a1 in ascendin

        char[] a2=s2.toCharArray();
        Arrays.sort(a2);

        int n=s1.length();
        for(int i=0;i<n;i++){
            if(a1[i]!=a2[i]){//This line checks if the character at index i in a1 is not equal to the character at the same index in a2.

                return a2[i];
            }
        }
        return a2[n];
    }

    }
