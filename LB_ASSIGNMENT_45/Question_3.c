#include<stdio.h>

int Strlen(char *str)
{
    static int iCount = 0;
    
    while (str[iCount] != '\0')
    {
        iCount++;

        Strlen(str);
    }
    
    return iCount;
}

int main()
{
    char iValue[50] = {'\0'};
    int iRet = 0;

    printf("Enter string :\n");
    scanf("%[^'\n']s",&iValue);

    iRet = Strlen(iValue);

    printf("%d\n",iRet);

    return 0;
}