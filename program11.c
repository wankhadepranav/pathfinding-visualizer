//3.0 +1 will be :
//a) integer
//b) floating number
//c)character
#include<stdio.h>
int main(){
  float a=3.0;
  int b=1;
  //perform the addition and castthe result to a character 
  char result =(char)(a+b);
  printf("The result of %.2f + %d as a character is :%c\n",a,b,result);
  return 0;
}