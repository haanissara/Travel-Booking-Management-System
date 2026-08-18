public class BudgetHotel extends Hotel
{ 
  public BudgetHotel()
  {
     super();
  }
                  
  public BudgetHotel(String name, String location, double price,  String perNight)
  { 
     super(name,location,price,perNight);
  }

  //@override
  public void DisplayInfo()
  {
     //DecimalFormat df = new DecimalFormat ("#.##");
     System.out.println("BUDGET HOTEL >> "+name+"at "+location+ " |PRICE: RM"+price+""+perNight);
  }
 
}
