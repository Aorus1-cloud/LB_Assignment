class Tax
{
    public static void IncomeTax(int Earning)
    {
        double tax = 0;

        if(Earning > 0 && Earning <= 250000)
        {
            tax = 0;
        }
        else if(Earning > 250000 && Earning <= 500000)
        {
            tax = tax + (5.0 / 100.0)*(Earning - 250000);
        }
        else if(Earning > 500000 && Earning <= 1000000)
        {
            tax = tax + (5.0 / 100.0)*(250000);
            tax = (20.0 / 100.0 ) * (Earning - 500000);
        }
        else if(Earning > 1000000)
        {
            tax = tax + (5.0 / 100.0)*(250000);
            tax = (20.0 / 100.0 ) * (500000);
            tax = (30.0 / 100.0)* (Earning - 1000000);
        }

        System.out.println("Annual Income : "+Earning+"₹");
        System.out.println("Total Tax payable : "+tax+"₹");
    }
}

public class Question_5 {
    public static void main(String[] args) {
        Tax.IncomeTax(240000);
        System.out.println();
        Tax.IncomeTax(360000);
        System.out.println();
        Tax.IncomeTax(660000);
        System.out.println();
        Tax.IncomeTax(2060000);
        
    }
}
