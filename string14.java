//by method of counting
import java.util.*;
public class string14 {

    public static char findExtra(String s1,String s2){
        int count[]= new int[26];
        int n=s1.length();
        for(int i=0;i<n;i++)
        {
            count[s2.charAt(i) - 'a']++;
            count[s1.charAt(i) - 'a']--;

        }
         count[s2.charAt(n)-'a']++;
         for(int i=0;i<26;i++)
         {
            if(count[i]==1)//This line checks if the count of the character at index i is 1, indicating that this character is the extra one in s2.
              return(char)(i + 'a');//This line returns the character corresponding to the index i by converting it back to a character using (char)(i + 'a').
         }
         return 0;
    }
    public  static void main(String[]args){
        String s1="aabcbc";
        String s2="abbccba";
        System.out.println(findExtra(s1,s2));
    }
}