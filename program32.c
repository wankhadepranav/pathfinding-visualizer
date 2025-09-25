//Q:write a program to sum first ten natural number using while loop.

#include<stdio.h>
int main(){
    int i=1,sum=0,n=10;
    printf("Enter the value of n\n");
    scanf("%d",&n);
    while(i<=n){
        sum+=1;
        i++;
    }
    printf("The value of sum(1 to 10) is %d\n",sum);
    return 0;
}