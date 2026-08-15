import java.util.*;
import java.io.*;

class Question_1
{
    public static void main(String A[])
    {
        Scanner sc = new Scanner(System.in);

        String Filename = null;

        System.out.println("Enter the filename : ");
        Filename = sc.nextLine();

        try
        {
            FileInputStream fileobj = new FileInputStream(Filename);

            System.out.println("File opened Successfully");
        }
        catch(FileNotFoundException fobj)
        {
            System.out.println("No such file : "+fobj);
        }
    }
}