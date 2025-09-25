//function and recurtion
#include<stdio.h>
void display();//funtion prototype
int main(){
    int a;

    printf("Initializing display funtion \n");
    display();
    printf("Display funtion finishing its work\n");
   
    return 0;
}

void display(){
    printf("This is display\n");
}    