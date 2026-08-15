import java.util.*;
import java.io.*;

class Question_3
{
    public static void main(String[] args) 
    {
        String dirName  = null;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the directory name : ");
        dirName = sc.nextLine();

        File file = new File(dirName);

        if(file.mkdir())
        {
            System.out.println("Directory created successfully");
        }
        else
        {
            System.out.println("unable to create directory");
        }
    }
}
