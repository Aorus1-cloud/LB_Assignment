import java.util.*;
import java.io.*;

class Question_1
{
    public static void main(String[] args) 
    {
        String Filename1  = null;
        String Filename2  = null;
        String data = null;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the source file name : ");
        Filename1 = sc.nextLine();

        System.out.println("Enter the destination file name : ");
        Filename2 = sc.nextLine();

        try 
        {
            BufferedReader srcFile = new BufferedReader(new FileReader(Filename1));

            File File2 = new File(Filename2);

            BufferedWriter destFile = new BufferedWriter(new FileWriter(File2));

            destFile.flush();

            data = srcFile.readLine();

            while (data != null ) 
            {
                System.out.println(data);
                destFile.write(data);

                data = srcFile.readLine();
            }

            destFile.flush();
        } 
        catch (Exception e) {
            System.out.println("Exception occured during the operation : "+e);
        }
    }
}
