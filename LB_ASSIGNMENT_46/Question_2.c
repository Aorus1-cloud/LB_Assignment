#include<stdio.h>

int Max(int iNo)
{
    static int iMax = 0;

    if(iMax == 0 && (iNo % 10) != 0)
    {
        iMax = (iNo % 10);
    }

    if(iNo > 0)
    {
        if(iMax < iNo % 10)
        {
            iMax = (iNo % 10);
        }

        Max(iNo/10);
    }

    return iMax;
}

int main()
{
    int iRet = 0,iValue = 0;

    printf("Enter Number : ");
    scanf("%d",&iValue);

    iRet = Max(iValue);

    printf("%d\n",iRet);

    return 0;
}