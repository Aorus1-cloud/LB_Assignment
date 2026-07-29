#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>
#include<string.h>

int WriteFile(char FName[],char string[])
{
    int fd = 0;
    int iRet = 0;

    fd = open(FName,O_APPEND | O_WRONLY);

    if(fd == -1)
    {
        printf("Unable to open file\n");
        return -1;
    }

    iRet = write(fd,string,strlen(string));

    return iRet;
}

int main()
{
    char Filename[100] = {'\0'};
    char Str[100] = {'\0'};
    int iRet = 0;

    printf("Enter File Name : ");
    scanf("%[^'\n']s",Filename);

    printf("Enter a string : ");
    scanf(" %[^'\n']s",Str);

    iRet = WriteFile(Filename,Str);

    printf("%d number of bytes written\n",iRet);
    return 0;
}
