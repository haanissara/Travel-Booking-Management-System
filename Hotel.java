import javax.swing.*;
//import java.text.*;
 
//superClass 
public class Hotel
{
  protected String name;
  protected double price;
  protected String location;
  protected String perNight;
  //DecimalFormat df = new DecimalFormat ("#.##");
              //normal constructor
              //parameter kena berbeza dengan attribute yang dah declare kat atas
              
  public Hotel()
  {
    name = "";
    location = "";
    price = 0.0;
    perNight = "";
  }
  
  public Hotel(String n, String l, double p, String Pn)
  {
    name = n;
    location = l;
    price = p;
    perNight = Pn;
  }
  
  public String getName()
  {
     return name;
  }
  
  public String getLocation()
  {
     return location;
  }
  
  public double getPrice()
  {
     return price;
  }
  
  public String getPerNight()
  {
     return perNight;
  }
  
  public double calcHotelTotPrice(int days)
  {
     int nights = days - 1;
     return price * nights;
  }  
  
  
  public void DisplayInfo()
  {
    System.out.println("HOTEL: "+name+" |LOCATION: "+location+" |PRICE: RM"+price+""+perNight);
  }
 
}



  
  