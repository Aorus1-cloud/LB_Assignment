import java.util.*;
import java.io.*;

class Question_2
{
    public static void main(String[] args) 
    {
        String Filename1  = null;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the file name : ");
        Filename1 = sc.nextLine();

        File file = new File(Filename1);

        if(file.isDirectory())
        {
            System.out.println("It is a special file");
        }
        else
        {
            System.out.println("It is a regular file");
        }

        // try
        // {
        //     BufferedReader fileobj = new BufferedReader(new FileReader(Filename1));
        // }
        // catch(FileNotFoundException fnobj)
        // {
        //     System.out.println("No such file");
        // }
    }
}
