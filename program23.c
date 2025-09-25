//write a program to print natural number from 10 to 20 when initial loop counter i is initialized to 0.
#include <stdio.h>
int main ()
{   
    int i =0;
    while(i<=20)
    {
        if(i>=10){
            printf("The value of i is %d\n",i);
        }
        i++;//increment=i=i+1;
    }
    
    return 0;

}