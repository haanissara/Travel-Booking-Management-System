import javax.swing.*;

public class BookDate
{
  protected int days;
  protected String checkIn;
  protected String checkOut;
  
  public BookDate()
  {
    days = 0;
    checkIn = "";
    checkOut = "";
  }
  
  public BookDate(int d, String ci, String co)
  {
    days = d;
    checkIn = ci; 
    checkOut = co;
  }
  
  public void setDays(int d)
  {
     days = d;
  }
  
  public void setCheckIn(String ci)
  {
     checkIn = ci;
  }
  
  public void setCheckOut(String co)
  {
     checkOut = co;
  }
  
  public void setDate()//setter untuk ubah input
  {
    //inputDialog untuk display prompt ke user
    //messageDialog untuk display ayat kita without user nak input pape
    days = Integer.parseInt(JOptionPane.showInputDialog(null,"HOW MANY DAYS WOULD YOU LIKE TO STAY: "));
    checkIn = JOptionPane.showInputDialog(null,"ENTER YOUR CHECK-IN DATE(DD/MM/YY): ");
    checkOut = JOptionPane.showInputDialog(null,"ENTER YOUR CHECK-OUT DATE(DD/MM/YY): ");
  }

  public int getDays()
  {
    return days;
  }
  
  public String getCheckIn()
  {
    return checkIn;
  }
  
  public String getCheckOut()
  {
    return checkOut;
  }
  
  public void showBookingDate()
  {
     JOptionPane.showMessageDialog(null,"DAYS: "+days+"\nCHECK-IN: "+checkIn+"\nCHECK-OUT: "+checkOut, "BOOKING DATE",JOptionPane.INFORMATION_MESSAGE);
    
     int choose = JOptionPane.showConfirmDialog(null,"DO YOU WANT TO CHANGE THE DATE?","CONFIRM ",JOptionPane.YES_NO_OPTION);
     if (choose == JOptionPane.YES_OPTION)
     {
        setDate();//for user to input again
        showBookingDate();//to update user new input
     }
   }

}
