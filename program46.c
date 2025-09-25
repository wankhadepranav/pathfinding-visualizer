#include<stdio.h>
int sum(int a,int b);
int main(){
    int a=2,b=4;
    printf("The value of a and b is %d\n",a,b);
    printf("The value of 4+7 is %d\n", sum(a,b));
    printf("The value of a nad b after function  call is %d and %\n",a,b);

    return 0;

}
int sum(int a,int b){
    int c;
    c=a+b;
    b=3434;
    a=23432;
    return c;
}