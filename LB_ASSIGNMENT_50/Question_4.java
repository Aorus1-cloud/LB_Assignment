import java.util.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.*;

class Question_4
{
    public static void main(String[] args) 
    {
        String Filename1  = null;
        int read = 0;
        int BufferSize = 4096;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter filename : ");
        Filename1 = sc.nextLine();
        
        try
        {
            InputStream file = Files.newInputStream(Paths.get(Filename1));

            MessageDigest digest = MessageDigest.getInstance("MD5");
            byte bytes[] = new byte[BufferSize];

            while ((read = file.read(bytes)) != -1) 
            {
                digest.update(bytes,0,read);    
            }

            byte hash[] = digest.digest();

           String hexString = HexFormat.of().formatHex(hash);

           System.out.println(hexString);
        }
        catch(IOException iobj)
        {
            System.out.println("Cannot read the file");
        }
        catch(NoSuchAlgorithmException nobj)
        {
            System.out.println("Invalid Algorithm");
        }
    }
}
