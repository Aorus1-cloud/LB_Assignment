class Ecom
{
    private String Mtype;

    public Ecom(String A)
    {
        A = A.trim();

        this.Mtype = A;
    }

    public void CalculateDiscount(int Amount)
    {
        double DPrice = 0;

        if(Amount >= 5000)
        {
            DPrice = Amount - (((double)20 / (double)100 )*Amount);
        }
        else if(Amount >= 2000 && Amount < 5000)
        {
            DPrice =Amount - (((double)10/(double)100)*Amount);
        }
        else if(Amount < 2000)
        {
            DPrice = Amount;
        }

        if(this.Mtype == "Premium")
        {
            DPrice = DPrice - (((double)5/(double)100)*DPrice);
        }

        System.out.println("Original Amount : "+Amount+"₹");
        System.out.println("Discount Discount : "+(Amount - DPrice)+"₹");
        System.out.println("Final Amount : "+DPrice+"₹");
    }
}


public class Question_5 {
    public static void main(String[] K) {
        Ecom eobj = new Ecom("Regular");
        Ecom eobj2 = new Ecom("Premium");

        eobj.CalculateDiscount(5000);
        eobj2.CalculateDiscount(5000);  
    }    
}
