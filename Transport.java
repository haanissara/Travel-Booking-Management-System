import java.util.*;
//import java.text.*;

public class Transport
{
  protected String Tname;
  protected String Tbrand;
  protected double Tprice;
  protected String perNight;
  //DecimalFormat df = new DecimalFormat ("#0.00");
  
  //default construtor
  public Transport()
  {
     Tname = "";
     Tbrand = "";
     Tprice = 0.00;
     perNight = "";
  }
  
  //normal constructor ada parameter
  public Transport(String n, String b, double p, String pN)
  {
     Tname = n;
     Tbrand = b;
     Tprice = p;
     perNight = pN;
  }
  
  public String getTname()
  {
     return Tname;
  }
  
  public String getTbrand()
  {
     return Tbrand;
  }
  
  public double getTprice()
  {
     return Tprice;
  }
  
  public String getPerNight()
  {
     return perNight;
  }
 
  public double calcTransportTotPrice(int hour)
  {
     return Tprice * hour;
  }  

  
  public void DisplayInfo()
  {
    System.out.println("TRANSPORT: "+Tname+" |BRAND: "+Tbrand+" |PRICE:RM "+Tprice+""+perNight);
   
  }
              
}
  
   

  
     
  
     