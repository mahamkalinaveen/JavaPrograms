// SOP example
// Data is passed as parameters instead of relying on global variables

#include <stdio.h>

void input(int *m1, int *m2, int *m3) {
    scanf("%d %d %d", m1, m2, m3);
}

float calculate(int m1, int m2, int m3) {
    return (m1 + m2 + m3) / 3.0;
}

int main() {
    int m1, m2, m3;

    input(&m1, &m2, &m3);

    float percentage = calculate(m1, m2, m3);

    printf("Percentage = %.2f\n", percentage);

    return 0;
}
