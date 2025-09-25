//write a program to determine  wheather a character entered by the user is lowrcase or not
#include<stdio.h>
int main(){
    char ch;
    printf("Enter your character\n");
    scanf("%c",&ch);
    //here we use %c for char**
    // 97-122 = a-z ASCII values
    if(ch<='122' && ch>='97'){
        printf("It is lowercase");
    }
    else{
        printf("It is not lowercase");
    }

    return 0;
}