#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>
#include<sys/stat.h>

int FileSize(char FName[])
{
    int fd = 0;

    struct stat sobj;

    fd = open(FName,O_RDONLY);

    if(fd == -1)
    {
        printf("Unable to open file\n");
        return -1;
    }

    stat(FName,&sobj);

    close(fd);

    return sobj.st_size;
}

int main()
{
    char Filename[100] = {'\0'};
    int iRet = 0;

    printf("Enter File Name : ");
    scanf("%[^'\n']s",Filename);

    iRet = FileSize(Filename);

    printf("Size of file is : %d\n",iRet);

    return 0;
}
