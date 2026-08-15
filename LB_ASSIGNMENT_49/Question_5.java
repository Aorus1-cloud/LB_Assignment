import java.util.*;
import java.io.*;

public class Question_5
{
    public static void main(String A[])
    {
        Scanner sc = new Scanner(System.in);
        String foldername = null;

        System.out.println("Enter the foldername : ");
        foldername = sc.nextLine();

        File folder = new File(foldername);

        File files[] = folder.listFiles();

        for(int i = 0;i < files.length;i++)
        {
            System.out.println("File "+i+" : "+files[i]);
        }
    }
}
