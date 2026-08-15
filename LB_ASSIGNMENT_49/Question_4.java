import java.util.*;
import java.io.*;

public class Question_4 
{
    public static void main(String A[])
    {
        Scanner sc = new Scanner(System.in);
        String filename = null;

        System.out.println("Enter the filename : ");
        filename = sc.nextLine();

        File file = new File(filename);

        try
        {
            FileOutputStream fileobj = new FileOutputStream(file);
        } 
        catch (FileNotFoundException fobj) 
        {
            System.out.println("Error Occured : "+fobj);
        }

        System.out.println("File opened Successfully");
    }
}
