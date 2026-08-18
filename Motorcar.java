public class Motorcar extends Transport
{
   public Motorcar()
   {
       super();
   }
   
   public Motorcar(String Tname, String Tbrand, double Tprice, String perNight)
   {
       super(Tname,Tbrand,Tprice,perNight);
   }
   
   //@override
   public void DisplayInfo()
   {
      //DecimalFormat df = new DecimalFormat ("0.00");
      System.out.println("MOTORCAR >> "+Tname+" |"+Tbrand+" |PRICE:RM "+Tprice+""+perNight);
   }
}