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

        if(file.exists() == false)
        {
            System.out.println("No such directory");
        }

        File files[] = file.listFiles();

        for(int i = 0;i < files.length;i++)
        {
            System.out.println("Name : "+files[i].getName()+" Size : "+files[i].length());
        }
    }
}
