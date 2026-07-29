#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>

int CountCapital(char FName[])
{
    // Open file in read mode
    // Read the data into local array
    // Count capital characters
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
        printf("Error Opening file \n");
        return -1;
    }

    iRet = read(fd,Arr,sizeof(Arr));

    for(i = 0;i < iRet;i++)
    {
        if(Arr[i] >= 'A' && Arr[i] <= 'Z')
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
    int iRet = 0;

    printf("Enter file name : ");
    scanf("%[^'\n']s",FileName);

    iRet = CountCapital(FileName);

    printf("Number of Capital characters are %d\n",iRet);

    return 0;
}