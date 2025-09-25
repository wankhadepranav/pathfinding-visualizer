//instruction and operators chapter 2
# include<stdio.h>
# include <math.h>  //for performing mathematical operation like power to something
int main(){
    int a=4;
    int b=3;
    int k=3.0/9;
    printf("The value of 4^5 is %d\n", 4^5);//will not produce 4 to the power 5
    //for that use funtion (pow) and write %f in printf ..
    printf("The value of 4 to the power 5 is  %f\n",pow(4,5));
    printf("The value of 4.3+5.4 is %f\n ",4.3+5.4);
    printf("The value of 5/4 is %d\n",5/4);
    printf("The value of 5.0/4 is %f\n",5.0/4);
    printf("The value of k is 3.0/9 %f\n",3.0/9);
    return 0;
}