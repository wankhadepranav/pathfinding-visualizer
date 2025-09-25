//Q:  write a program to check whether a given number is prime or not using loop..
 
 #include<stdio.h>
 int main(){ 
    int i,n=3 ,prime=1;
  
    for(i=2;i<=n;i++){
      if(n%1==0){
        prime=0;
        break;
      }  

    }   
if(prime==1){
    printf("This is a not prime number\n");
}
else{
    printf("This is  a prime number\n");
}
return 0;
    

 }