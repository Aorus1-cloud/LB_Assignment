#include<stdio.h>

void Display(int iNo)
{
    static int i = 1;

    i = iNo;

    if(i >= 1)
    {
        printf("%d\t*\t",i);
        i++;
        Display(iNo-1);
    }
}

int main()
{
    int iValue = 0;

    printf("Enter number :\n");
    scanf("%d",&iValue);

    Display(iValue);

    return 0;
}