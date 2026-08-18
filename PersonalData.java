import javax.swing.*;

public class PersonalData
{
  private String name;
  private int Pnumber, age;
  
  //normal constructor
  public PersonalData(String n, int a, int Pnum)
  {
     name = n;
     age = a;
     Pnumber = Pnum;
  }
  
  public void setName(String n)
  {
     name = n;
  }
  
  public void setAge(int a)
  {
     age = a;
  }
  
  public void setPnumber(int Pnum)
  {
     Pnumber = Pnum;
  }
  
  //setter untuk ubah data
  public void setData()//takyah letak parameter kalau nak user input data sendiri
                       //letak parameter kalau kita nak setkan data siap siap
  {
     name = JOptionPane.showInputDialog("ENTER YOUR FULL NAME: ");
     age = Integer.parseInt(JOptionPane.showInputDialog("ENTER YOUR AGE: "));
    Pnumber =  Integer.parseInt(JOptionPane.showInputDialog("ENTER YOUR PHONE NUMBER: "));
  }
  
  //getter untuk baca data
  public String getName()
  {
    return name;
  }
  
  public int getAge()
  {
    return age;
  }
  
  public int getPnumber()
  {
    return Pnumber;
  }
  
  public void ShowPersonalData()
  {
     JOptionPane.showMessageDialog(null,"NAME: "+name+"\nAGE: "+age+"\nPHONE NUMBER: "+Pnumber, "PERSONAL DATA",JOptionPane.INFORMATION_MESSAGE);
    
     int choose = JOptionPane.showConfirmDialog(null,"DO YOU WANT TO CHANGE THE DATA?","CONFIRM ",JOptionPane.YES_NO_OPTION);
     if (choose == JOptionPane.YES_OPTION)
     {
        setData();//for user to input again
        ShowPersonalData();//to update user new input
     }
     
   }
   
}