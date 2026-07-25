#include<stdio.h>

int Min(int iNo)
{
    static int iMin = 0,i = 0;

    if(iMin == 0 && i == 0)
    {
        iMin = (iNo % 10);
    }

    i++;

    if(iNo > 0)
    {
        if((iNo % 10) < iMin)
        {
            iMin = (iNo % 10);
        }

        Min(iNo/10);
    }

    return iMin;
}

int main()
{
    int iRet = 0,iValue = 0;

    printf("Enter Number : ");
    scanf("%d",&iValue);

    iRet = Min(iValue);

    printf("%d\n",iRet);

    return 0;
}