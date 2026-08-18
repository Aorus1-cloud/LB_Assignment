import java.util.Scanner;

class BankATM
{
    private int Balance;

    public BankATM(int Amount)
    {
        this.Balance = Amount;
    }

    public void CheckBalance()
    {
        System.out.println("Your Remaining balance is : "+this.Balance+"₹");
    }

    public void Withdraw(int Amount)
    {
        if(Amount <= 0)
        {
            System.out.println("Invalid Input Amount should be greater than 0 and a mulitple of 100₹");
        }
        else if(Amount > 25000)
        {
            System.out.println("Cannot withdraw more than 25,000₹ at a time");
        }
        else if(this.Balance < Amount)
        {
            System.out.println("Insufficient Amount available in your account");
        }
        else if((Amount % 100) != 0)
        {
            System.out.println("Withdrawing amount must be in multiple of 100₹");
        }
        else if((this.Balance - Amount) < 1000)
        {
            System.out.println("Insufficient Amount, balance must stay above 1000₹");
        }
        else
        {
            this.Balance = this.Balance - Amount;

            System.out.println("Successfully withdrawed : "+Amount+"₹");
            System.out.println("Available Balance is : "+this.Balance+"₹");
        }
    }
}

public class Question_2 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        BankATM jayesh = new BankATM(15000);
        BankATM mahesh = new BankATM(1200);
        BankATM rakesh = new BankATM(500);

        jayesh.CheckBalance();
        mahesh.CheckBalance();
        rakesh.CheckBalance();

        jayesh.Withdraw(1000);
        mahesh.Withdraw(300);
        rakesh.Withdraw(1);
    }    
}
