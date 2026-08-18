import java.util.HashMap;
import java.util.Scanner;

class University
{
    private HashMap<String,Integer> SubMarks;

    public University()
    {
        this.SubMarks = new HashMap<String,Integer>(5);
    }

    public void InsertMarksPerSubject()
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the subject name and marks below : ");

        for(int i = 0;i < 5;i++)
        {
            System.out.println("Enter Subject Name : ");
            String Sub = sobj.nextLine();

            System.out.println("Enter Subject Marks Name : ");
            int Marks = sobj.nextInt();

            Sub = Sub.trim();

            this.SubMarks.put(Sub, Marks);

            System.out.println();
            sobj.nextLine();                    // To prevent the subject scanner to take the enter key pressing or a newline character as a input character
        }
    }

    public void CalculateGrade()
    {
        int iAvg = 0;
        int iSum = 0;

        for(String S : this.SubMarks.keySet())
        {
            if(this.SubMarks.get(S) < 35)
            {
                System.out.println("Student have failed in "+S+"subject");
                return;
            }

            iSum = iSum + this.SubMarks.get(S);
        }

        iAvg = iSum / this.SubMarks.size();

        if(iAvg < 50)
        {
            System.out.println("You Have Passed");
        }
        else if(iAvg >= 50 && iAvg <60)
        {
            System.out.println("You have passed with second class");
        }
        else if(iAvg >= 60 && iAvg < 75)
        {
            System.out.println("You have passed with first class");
        }
        else if(iAvg >= 75 && iAvg <= 100)
        {
            System.out.println("You have passed with distinction");
        }
        else
        {
            System.out.println("Input Marks are incorrect please input correct marks value it should be out of 100");
        }
    }


}

public class Question_3 {
    public static void main(String[] S) {
        University uobj = new University();

        uobj.InsertMarksPerSubject();

        uobj.CalculateGrade();
    }    
}
