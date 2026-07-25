#include<stdio.h>

int Reverse(int iNo)
{
    static int iRev = 0;

    if(iNo > 0)
    {
        iRev = (iRev * 10)+(iNo % 10);

        Reverse(iNo / 10);
    }

    return iRev;
}

int main()
{
    int iRet = 0,iValue = 0;

    printf("Enter Number : ");
    scanf("%d",&iValue);

    iRet = Reverse(iValue);

    printf("%d\n",iRet);

    return 0;
}