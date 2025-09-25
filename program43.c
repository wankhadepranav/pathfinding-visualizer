//write a program using recursion to calculate nth element of fibonacci series.
#include<stdio.h>
float fib(float Fn);

int main(){
    float Fn;
    printf("Enter the value of Fn \n");
    scanf("%f",&Fn);
    printf("The value of the fib series is %f\n",fib(Fn));
    return 0;

}
float fib(float Fn){
   float result=(Fn=(Fn-1)+(Fn-2));
   return result;
}