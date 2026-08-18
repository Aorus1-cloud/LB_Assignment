class Bank
{
    public static void CheckEligible(int Age,int Income,int Credit,boolean ExistingLoan)
    {
        boolean bFlag = true;

        if(Age > 0 && Age < 21 || Age > 60)
        {
            bFlag = false;
            System.out.println("Loan Rejected : Age should be in range of 21 to 60");
        }
        else if(Income > 0 && Income <= 25000)
        {
            bFlag = false;

            System.out.println("Load Rejected : Income should be greater than 25000");
        }
        else if(Credit > 0 && Credit < 700)
        {
            bFlag = false;
            System.out.println("Loan Rejected : Credit Score should be greater than 700");
        }
        else if(ExistingLoan == true)
        {
            bFlag = false;
            System.out.println("Loan Rejected : No existing loan should be active");
        }

        if(bFlag == true)
        {
            System.out.println("Loan Approved");
        }
    }
}

public class Question_2 
{
    public static void main(String[] args) 
    {
        Bank.CheckEligible(19, 34000, 800, false);
        System.out.println();
        Bank.CheckEligible(21, 24000, 800, false);
        System.out.println();
        Bank.CheckEligible(21, 34000, 400, false);
        System.out.println();
        Bank.CheckEligible(29, 34000, 800, true);
        System.out.println();
        Bank.CheckEligible(29, 34000, 800, false);
    }
}