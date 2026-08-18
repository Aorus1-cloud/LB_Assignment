import java.util.Scanner;

class Library
{
    public static void CalculateFine(int Days)
    {
        if(Days < 0)
        {
            System.out.println("Invalid Input Days");
        }

        if(Days <= 7)
        {
            System.out.println("Returned On time. No Fine applicable");
        }
        else if(Days>7 && Days <= 12)
        {
            int Fine = (Days - 7) * 5;

            System.out.println("Total Fine to be paid : "+Fine+"₹");
        }
        else
        {
            int Fine = ((Days - 7) - (Days - 12)) * 5;
            
            Fine = Fine + (Days - 12)*10;

            System.out.println("Total Fine to be paid : "+Fine+"₹");
        }
    }
}


class Question_1
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int Days = 0;

        System.out.println("Enter the days you borrowed the books for : ");
        Days = sobj.nextInt();

        Library.CalculateFine(Days);
    }
}