class ParkingLot
{
    public static void CalculateFee(int Hours)
    {
        int fee = 0;

        if(Hours <= 2)
        {
            fee = fee + 20;
        }
        else if(Hours > 2 && Hours <= 10)
        {
            fee = fee + 20;

            fee = fee + ((Hours - 2)*10);
        }
        else if(Hours > 10)
        {
            fee = fee + 20;

            fee = fee + 80;

            fee = fee + 50;
        }
    
        System.out.println("Your Parking Duration : "+Hours);
        System.out.println("Your Parking Fee : "+fee+"₹");
    }
}


class Question_1
{
    public static void main(String[] args) 
    {
        ParkingLot.CalculateFee(2);
        System.out.println();
        ParkingLot.CalculateFee(3);
        System.out.println();
        ParkingLot.CalculateFee(10);
        System.out.println();
        ParkingLot.CalculateFee(15);
    }
}