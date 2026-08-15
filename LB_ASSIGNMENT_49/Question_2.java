import java.util.*;
import java.io.*;

class Question_2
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
            BufferedReader fileobj = new BufferedReader(new FileReader(Filename));

            System.out.println("File opened Successfully");

            data = fileobj.readLine();

            while (data != null) {
                System.out.println(data);

                data = fileobj.readLine();
            }
        }
        catch(FileNotFoundException fobj)
        {
            System.out.println("No such file : "+fobj);
        }
        catch(IOException iobj)
        {
            System.out.println("Error Occured during io : "+iobj);
        }
    }
}