import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.*;

class Question_1
{
    public static void main(String[] args) throws Exception
    {
        Scanner sobj = new Scanner(System.in);

        int iRet = 0;
        byte Buffer[] = new byte[1024];

        System.out.println("Enter the directory name : ");
        String str = sobj.nextLine();
        
        File Dir = new File(str);
        
        if(Dir.exists() == true && Dir.isDirectory() == true)
        {
            FileOutputStream foobj = new FileOutputStream(new File("Marvellous.txt"));

            File files[] = Dir.listFiles();

            for(int i = 0; i < files.length;i++)
            {
                if(files[i].isFile() == true)
                {
                    FileInputStream fiobj = new FileInputStream(files[i]);

                    String Header = "";

                    Header = Header + (files[i].getName());
                    Header = Header + (" ");
                    Header = Header + (String.valueOf(files[i].length()));

                    String spaces = " ".repeat((100 - Header.length()));

                    foobj.write((Header+spaces).getBytes());

                    while ((iRet = fiobj.read(Buffer)) != -1) 
                    {
                        foobj.write(Buffer,0,iRet);
                        Arrays.fill(Buffer,0,iRet, (byte) 0);
                    }
                }
            }
        }   
        else
        {
            System.out.println("No such Directory.Input Correct directory name or given name is not a directory");
        }
    }
}