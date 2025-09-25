//write a program to find wheather a year entered by the user is a leap year or not.take year as an input  from the user.
#include <stdio.h>
int main(){
    int year;
    
    printf("Enter your year");
    scanf("%d",&year);

    if(year%4==0)
        printf("this is a leap year ");
    else 
          printf("this is not leap year");
    return 0;
}