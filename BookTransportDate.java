import javax.swing.*;

//showInputDialog untuk user input data
//showMessageDialog untuk display input user

public class BookTransportDate
{
  protected int hour;
  protected String PickUp;
  protected String DropOff;
  
  public BookTransportDate(int h, String p, String d)
  {                                         
     hour = h;
     PickUp = p;
     DropOff = d;
  }
  
  public void setHour(int h)
  {
     hour = h;
  }
  
  public void setPickUp(String p)
  {
     PickUp = p;
  }
  
  public void setDropOff(String d)
  {
     DropOff = d;
  }
  
  public void setBookTransportDate()//setter untuk ubah input
  {
      hour = Integer.parseInt(JOptionPane.showInputDialog(null,"HOW MANY HOURS WOULD YOU LIKE TO BOOK: "));
      PickUp = JOptionPane.showInputDialog(null,"ENTER TIME OF PICK-UP IN 24H (HH : MM): ");
      DropOff = JOptionPane.showInputDialog(null,"ENTER TIME OF DROP-OFF IN 24H (HH : MM): ");
  }
  
  int getHour()
  {
     return hour;
  }
  
  String getPickUp()
  {
     return PickUp;
  }
  
  String getDropOff()
  {
     return DropOff;
  }
  
  public void showBookingTransportDate()//method biasa
  {
     JOptionPane.showMessageDialog(null,"HOURS: "+hour+"\nPICK-UP TIME: "+PickUp+"\nDROP-OFF TIME: "+DropOff,"TRANSPORT BOOKING DATE",JOptionPane.INFORMATION_MESSAGE);
  
     int choose = JOptionPane.showConfirmDialog(null,"DO YOU WANT TO CHANGE THE TIME?","CONFIRM ",JOptionPane.YES_NO_OPTION);
     if (choose == JOptionPane.YES_OPTION)
     {
        setBookTransportDate();//for user to input again
        showBookingTransportDate();//to update user new input
     }
  }
}
   
      
  
   