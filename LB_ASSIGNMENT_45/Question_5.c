#include<stdio.h>

int Display(int iNo)
{
    static int iSum = 1;

    if(iNo > 0)
    {
        iSum = iSum * (iNo % 10);

        Display(iNo / 10);
    }

    return iSum;
}

int main()
{
    int iValue = 0,iRet = 0;

    printf("Enter number :\n");
    scanf("%d",&iValue);

    iRet = Display(iValue);

    printf("%d\n",iRet);

    return 0;
}