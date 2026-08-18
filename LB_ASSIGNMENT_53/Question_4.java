class Mama
{
    public static void Challan(boolean helmet,boolean License ,boolean Overspeeding)
    {
        int challan = 0;

        if(helmet == false)
        {
            challan = challan + 500;
        }

        if(License == false)
        {
            challan = challan + 1000;
        }

        if(Overspeeding == true)
        {
            challan = challan + 1500;
        }

        System.out.println("Total Challan : "+challan+"₹");
    }
}

public class Question_4 
{
    public static void main(String[] args) {
        Mama.Challan(false, true, false);
        System.out.println();
        Mama.Challan(false, false, false);
        System.out.println();
        Mama.Challan(false, false, true);
    }
}
