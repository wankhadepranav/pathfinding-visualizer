//write a function  to convert celcius temperature into fahrenhiet.
#include <stdio.h>

float celsius_to_fahrenheit(float celsius) {
    if (celsius == 0)
        return 32.0;
    else
        return (celsius_to_fahrenheit(celsius - 1.0) + 1.8);
}

int main() {
    float celsius, fahrenheit;
    
    printf("Enter temperature in Celsius: ");
    scanf("%f", &celsius);
    
    fahrenheit = celsius_to_fahrenheit(celsius);
    
    printf("%.2f Celsius is equal to %.2f Fahrenheit.\n", celsius, fahrenheit);
    
    return 0;
}