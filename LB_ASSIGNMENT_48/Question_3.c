#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>

void ReadFile(char FName[])
{
    int fd = 0;
    int iRet = 0;
    int i = 0;
    char Arr[100] = {'\0'};

    fd = open(FName,O_RDONLY);

    if(fd == -1)
    {
        printf("Unable to open file\n");
        return;
    }

    iRet = read(fd,Arr,sizeof(Arr));

    for(i = 0;i < iRet;i++)
    {
        printf("%c",Arr[i]);
    }

    printf("\n");

    close(fd);
}

int main()
{
    char Filename[100] = {'\0'};

    printf("Enter File Name : ");
    scanf("%[^'\n']s",Filename);

    ReadFile(Filename);

    return 0;
}
