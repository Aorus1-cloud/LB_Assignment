import java.io.File;
import java.io.FileOutputStream;
import java.util.*;

class Question_1
{
    public static void main(String[] args) throws Exception
    {
        Scanner sobj = new Scanner(System.in);

        
        System.out.println("Enter the directory name : ");
        String str = sobj.nextLine();
        
        File Dir = new File(str);
        
        if(Dir.exists() == true && Dir.isDirectory() == true)
        {
            FileOutputStream foobj = new FileOutputStream(new File("Marvellous.txt"));

            File files[] = Dir.listFiles();

            int iCount = 1;

            for(int i = 0; i < files.length;i++)
            {
                if(files[i].isFile() == true)
                {
                    foobj.write((iCount+" : "+files[i].getName()+"\n").getBytes());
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