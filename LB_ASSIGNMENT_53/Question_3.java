class Warehouse
{
    private int product_stock;

    public Warehouse(int qnt)
    {
        this.product_stock = qnt;
    }

    public void order(int Quantity)
    {
        if(Quantity < 0)
        {
            System.out.println("Invalid Input");
        }

        if(Quantity > product_stock)
        {
            System.out.println("Insufficient Stock , Cannot process order");
        }
        else
        {
            product_stock = product_stock - Quantity;

            System.out.println("Order Processed Successfully");
            System.out.println("Remaining Stock : "+product_stock+" units");

            if(product_stock < 5)
            {
                System.out.println("Low Stock Alert!");
            }
        }
    }

    public void stock_count(int Quantity)
    {
        System.out.println("Current quantity of the product is : "+this.product_stock+" units");
    }
}

public class Question_3 
{
    public static void main(String[] args) 
    {
        Warehouse bread = new Warehouse(100);
        Warehouse egg = new Warehouse(7);
        Warehouse milk= new Warehouse(2);

        bread.order(5);
        System.out.println();
        egg.order(3);
        System.out.println();
        milk.order(3);
    }    
}
