import java .util.*;
public class string18 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String  a=sc.nextLine();
        int start=0;
        int end=a.length()-1;//because string starts from 0,1,2,3..
        boolean isPal=true;
        while(start<end){
            if(a.charAt(start)!=a.charAt(end)){
                isPal=false;
                break;
    
            }
            start++;end--;

        }
        if(isPal==true){
            System.out.println("Yes");
        }
        else{
            System.out.println("no");
        }


        }

    }
