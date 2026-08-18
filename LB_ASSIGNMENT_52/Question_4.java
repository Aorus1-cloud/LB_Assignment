class ElectricityCompany
{
    private int unitsUsed;
    
    public ElectricityCompany(int i)
    {
        if(i < 0)
        {
            System.out.println("Units cannot be negative");
        }

        this.unitsUsed = i;
    }

    public void CalculateBill()
    {
        int BillAmount = 0;

        if(this.unitsUsed <= 100)
        {
            BillAmount = unitsUsed * 5;
        }
        else if(this.unitsUsed > 100 && this.unitsUsed <=200)
        {
            BillAmount = BillAmount + ((this.unitsUsed - (this.unitsUsed - 100))*5);

            BillAmount = BillAmount + ((this.unitsUsed - 100)*7);

        }
        else if(this.unitsUsed > 200)
        {
            BillAmount = BillAmount + ((this.unitsUsed - (this.unitsUsed - 100))*5);

            BillAmount = BillAmount + ((this.unitsUsed - (this.unitsUsed - 200))-100)*7;

            BillAmount = BillAmount + (this.unitsUsed - 200)*10;
        }

        System.out.println("Your total units are : "+this.unitsUsed+" units");
        System.out.println("Your Electricity bill is : "+BillAmount+"₹");      
    }

}

public class Question_4 
{
    public static void main(String[] args) {
        ElectricityCompany eobj = new ElectricityCompany(250);

        eobj.CalculateBill();
    }    
}
