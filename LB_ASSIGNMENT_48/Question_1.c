#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>

void OpenFile(char FName[])
{
    int fd = 0;

    fd = open(FName,O_RDONLY);

    if(fd == -1)
    {
        printf("Cannot open file\n");
        return;
    }
    else
    {
        printf("File Opened Successfully\n");
        close(fd);
    }
}

int main()
{
    char Filename[100] = {'\0'};

    printf("Enter File Name : ");
    scanf("%[^'\n']s",Filename);

    OpenFile(Filename);

    return 0;
}
