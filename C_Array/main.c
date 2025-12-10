#include <stdio.h>

int main() {
    int arr[10] = {1, 2, 3};
    int size = 3;

    arr[size++] = 4;


    for (int i = 1; i < size - 1; i++)
        arr[i] = arr[i + 1];
    size--;


    for (int i = 0; i < size; i++)
        printf("%d ", arr[i]);

    return 0;
}
