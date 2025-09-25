//write aprogram using function to print the following pattern(first n lines)
#include<stdio.h>
void printpattern(int n);
int main(){
    int n=15;
    printpattern(n);
    return 0;
}
void  printpattern(int n){
    if(n==1){          //if we take value one it will run and then it will return
        printf("*\n");
        return;
    }
    printpattern(n-1);
    for(int i=0;i<(2*n-1);i++){
        printf("*");
    }
    printf("\n");
}


