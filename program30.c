#include<stdio.h>
int main(){
    int n;

    printf("Enter your number\n");
    scanf("%d",&n);

    printf("Multiplication table of %d:\n",n);
    for(int i=1;i<=n;i++){
        printf("%d*%d=%d\n",i,n*i);
    }
    return 0;
}