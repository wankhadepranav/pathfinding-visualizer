//write a programm to change the value of a variable to ten times of its current value.Write a funtion and pass the value by reference.
#include <stdio.h>

void multiplyByTen(int *num) {
    *num = (*num) * 10;
}

int main() {
    int number;

    // Input
    printf("Enter a number: ");
    scanf("%d", &number);

    // Call the function to multiply the number by 10
    multiplyByTen(&number);

    // Output the result
    printf("The value after multiplying by 10 is: %d\n", number);

    return 0;
}
