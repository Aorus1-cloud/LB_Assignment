#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>

int CountChar(char FName[], char Ch)
{
// Open file in read mode
// Read the data into local array
// Count occurrences of Ch
// Close the file
// Return its frequency.

    int fd = 0;
    char Arr[100] = {'\0'};
    int iRet = 0;
    int i = 0;
    int iCount = 0;

    fd = open(FName,O_RDONLY);

    if(fd == -1)
    {
        printf("Unable to open file\n");
        return -1;
    }

    iRet = read(fd,Arr,sizeof(Arr));

    for(i = 0;i < iRet;i++)
    {
        if(Arr[i] == Ch)
        {
            iCount++;
        }
    }

    close(fd);

    return iCount;
}

int main()
{
    char FileName[30];
    char ch = '\0';
    int iRet = 0;

    printf("Enter file name : ");
    scanf("%[^'\n']s",FileName);

    printf("Enter the character : ");
    scanf(" %c",&ch);

    iRet = CountChar(FileName,ch);

    printf("Frequency of characters is %d\n",iRet);

    return 0;
}