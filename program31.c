//Q: write a program to print multiplication table of 10 in reversed order

#include<stdio.h>
int main (){
    int n;
    int i;
    printf("Enter your number\n");
    scanf("%d",&n);
    
    printf("The multiplication table of %d\n",n);
    for(int i=10;i;i--){
        printf(" %d*%d=%d\n",i,n*i);

    }
}