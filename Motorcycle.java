public class Motorcycle extends Transport
{
   public Motorcycle()
   {
      super();
   }
   
   public Motorcycle(String Tname, String Tbrand, double Tprice, String perNight)
   {
      super(Tname,Tbrand,Tprice,perNight);
   }
   
   //@overrride
   public void DisplayInfo()//display info takde parameter
   {
      //DecimalFormat df = new DecimalFormat("0.00");
      System.out.println("MOTORCYCLE >> "+Tname+" |"+Tbrand+" |PRICE:RM "+Tprice+""+perNight);
   }
} 