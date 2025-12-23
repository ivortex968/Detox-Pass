#include <stdio.h>

int main() {
    int liters, distance;

    printf("Enter the no of liters to fill the tank\n");
    if (scanf("%d", &liters) != 1) {
        return 0;
    }

    if (liters <= 0) {
        printf("%d is an Invalid Input\n", liters);
        return 0;
    }

    printf("Enter the distance covered\n");
    if (scanf("%d", &distance) != 1) {
        return 0;
    }

    if (distance <= 0) {
        printf("%d is an Invalid Input\n", distance);
        return 0;
    }

    double litersPer100 = ((double)liters / distance) * 100;

    double miles = distance * 0.6214;
    double gallons = liters * 0.2642;
    double milesPerGallon = miles / gallons;

    printf("Liters/100KM\n");
    printf("%.2f\n", litersPer100);

    printf("Miles/gallons\n");
    printf("%.2f\n", milesPerGallon);

    return 0;
}
