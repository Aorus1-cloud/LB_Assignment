import java.io.File;
import java.util.*;

class Question_1
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the directory name : ");
        String str = sobj.nextLine();

        File Dir = new File(str);

        if(Dir.exists() == true && Dir.isDirectory() == true)
        {
            File files[] = Dir.listFiles();

            int iCount = 1;

            for(int i = 0; i < files.length;i++)
            {
                if(files[i].isFile() == true)
                {
                    System.out.println("File : "+iCount+" Name : "+files[i].getName());
                    iCount++;
                }
            }
        }   
        else
        {
            System.out.println("No such Directory.Input Correct directory name or given name is not a directory");
        }
    }
}