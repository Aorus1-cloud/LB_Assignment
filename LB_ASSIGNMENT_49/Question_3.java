import java.util.*;
import java.io.*;

class Question_3
{
    public static void main(String A[])
    {
        Scanner sc = new Scanner(System.in);
        String Filename = null;
        String data = null;

        System.out.println("Enter the filename : ");
        Filename = sc.nextLine();

        try
        {
            BufferedWriter fileobj = new BufferedWriter(new FileWriter(Filename,true));

            data = "Jay Ganesh...";

            fileobj.write(data);

            fileobj.close();
            sc.close();
        }
        catch(FileNotFoundException fobj)
        {
            System.out.println("No such file : "+fobj);
        }
        catch(IOException iobj)
        {
            System.out.println("Error Occured during io : \n"+iobj);
        }
    }
}