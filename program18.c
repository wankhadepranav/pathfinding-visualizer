//Q. write a program to find out whether a student is pass or fail;if it requires total 40% and at least 33% in each subject to pass asumme  3 subjects and take  marks as input from the user.
#include <stdio.h>
int main(){
    int physics,chemistry,maths;
    float total;

    printf("Enter physics marks\n");
    scanf("%d",&physics);

     printf("Enter chemistry marks\n");
    scanf("%d",&chemistry);

     printf("Enter maths marks\n");
    scanf("%d",&maths);
    
    total=(physics+chemistry+maths)/3;
    if((total<40 || physics<33 || chemistry<33 || maths<33)){
        printf("Your total percentage is %f and you are fail\n",total);

    }
else{
    printf("Your total percentage is %f and you are pass\n",total);

}
    return 0;
}
