// POP Example
//Everything revolves around procedures (functions), and data is often shared globally.

#include <stdio.h>

int m1, m2, m3;   // Global variables

void input() {
	printf("enter marks for m1,m2,m3:");
    scanf("%d %d %d", &m1, &m2, &m3);
}

void calculate() {
    float percentage = (m1 + m2 + m3) / 3.0;
    printf("Percentage = %.2f\n", percentage);
}

int main() {
    input();
    calculate();
    return 0;
}
