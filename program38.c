//write a program eith the three funtion good moring ,good afternoon ,good night.
#include<stdio.h>
void Goodmorning();
void Goodafternoon();
void Goodnight();
int main(){

Goodmorning();
    return 0;
}
void Goodmorning(){
    printf("Good moring\n");
    Goodafternoon();

}
void Goodafternoon(){
    printf("Good afternnon\n");
    Goodnight();

}
void Goodnight(){
    printf("Good night\n");
}