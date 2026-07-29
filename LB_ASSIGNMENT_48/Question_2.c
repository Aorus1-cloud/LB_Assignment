#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>

void CreatFile(char FName[])
{
    int iRet = 0;

    iRet = creat(FName,0777);

    if(iRet == -1)
    {
        printf("Unable to create file\n");
        return;
    }

    printf("File Created Successfully\n");
}

int main()
{
    char Filename[100] = {'\0'};

    printf("Enter File Name : ");
    scanf("%[^'\n']s",Filename);

    CreatFile(Filename);

    return 0;
}
