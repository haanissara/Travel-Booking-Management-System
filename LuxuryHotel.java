//subClass for luxury hotel
public class LuxuryHotel extends Hotel
{
  public LuxuryHotel()
  {
    super();
  }
  
  public LuxuryHotel(String name, String location, double price, String perNight)
  {
     super(name,location,price,perNight);
  }
  
  //@override
  public void DisplayInfo()
  {
     System.out.println("LUXURY HOTEL >> "+name+"at "+location+" |PRICE: RM"+price+""+perNight);
  }
}
