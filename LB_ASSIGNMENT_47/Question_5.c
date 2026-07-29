#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>

void DisplayN(char FName[], int iSize)
{
    // Open file in read mode
    // Read that number of bytes into local array
    // Display on screen
    // Close the file

    int fd = 0;
    char Arr[100] = {'\0'};
    int iRet = 0;
    int i = 0;
    int iCount = 0;

    fd = open(FName,O_RDONLY);

    if(fd == -1)
    {
        printf("Unable to open file\n");
        return;
    }

    iRet = read(fd,Arr,iSize);

    for(i = 0;i < iRet;i++)
    {
        printf("%c",Arr[i]);
    }

    printf("\n");

    close(fd);
}

int main()
{
    char FileName[30];
    int iSize = 0;

    printf("Enter file name : ");
    scanf("%[^'\n']s",FileName);

    printf("Enter the number of characters : ");
    scanf(" %d",&iSize);

    DisplayN(FileName,iSize);

    return 0;
}