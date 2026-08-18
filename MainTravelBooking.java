import javax.swing.*;
import java.util.*;

public class MainTravelBooking
{
  public static void main (String args[])
  { 
        
        JOptionPane.showMessageDialog(null,
          "\t\tWELCOME TO OUR TRAVEL BOOKING MANAGEMENT SYSTEM"+
          "\nYOUR NEXT ADVENTURE IS ON YOUR WAY! DISCOVER COMFORT,"+
          "\nRELAX IN STYLE AND ENJOY EVERY MOMENT OF YOUR JOURNEY WITH US",
          "HELLO TOURISTS",
          JOptionPane.INFORMATION_MESSAGE);    
          
        String name = JOptionPane.showInputDialog("ENTER YOUR FULL NAME: ");
        int age = Integer.parseInt(JOptionPane.showInputDialog("ENTER YOUR AGE: "));
        int Pnumber = Integer.parseInt(JOptionPane.showInputDialog("ENTER YOUR PHONE NUMBER: "));
        
        //object from PersonalData 
        PersonalData pd = new PersonalData(name,age,Pnumber); 
       
        pd.ShowPersonalData();
    
        //read data with getter               //janganla lupakan kurungan after panggil guna getter
        System.out.println("NAME: "+pd.getName());
        System.out.println("AGE: "+pd.getAge());
        System.out.println("PHONE NUMBER: "+pd.getPnumber());
    
        Scanner s = new Scanner(System.in);

        Hotel[] Hotels =
        {
           new BudgetHotel("EASY REST HOTEL   ","PENANG",90,"/night"),
           new BudgetHotel("VALUE NIGHT INN   ","PENANG",95,"/night"),
           new LuxuryHotel("CRYSTAL COVE HOTEL","PENANG",135,"/night"),
           new BudgetHotel("RESTHUB CO        ","MELAKA",85,"/night"),
           new BudgetHotel("LOVE FAMILY HUB   ","MELAKA",90,"/night"),
           new LuxuryHotel("URBAN NEST HOTEL  ","MELAKA",120,"/night"),
           new BudgetHotel("CHILL&STAY IN     ","TERENGGANU",70,"/night"),
           new BudgetHotel("MINI COMFORT STAY ","TERENGGANU",80,"/night"),
           new LuxuryHotel("SAPPHIRE HOTEL IN ","TERENGGANU",90,"/night")
        };
    
        //display hotel list
        System.out.println("\nHOTEL LIST: ");
                            //ni nama command , amek Hotels sebab tu nama array kita 
        for (int i = 0; i < Hotels.length; i++)
        {
            System.out.print((i+1) + ". ");
            Hotels[i].DisplayInfo();
        }

        //user choose hotel from the display
        System.out.print("\nCHOOSE YOUR HOTEL ( 1 - 9 ): ");
        int choose = s.nextInt();
    
        Hotel selectedHotel = Hotels[choose-1];
        System.out.print("YOUR HOTEL IS: ");
        selectedHotel.DisplayInfo();
     
        int days = Integer.parseInt(JOptionPane.showInputDialog(null,"HOW MANY DAYS WOULD YOU LIKE TO STAY: "));
        String checkIn = JOptionPane.showInputDialog(null,"ENTER YOUR CHECK-IN DATE(DD/MM/YY): ");
        String checkOut = JOptionPane.showInputDialog(null,"ENTER YOUR CHECK-OUT DATE(DD/MM/YY): ");

        //nak buat object kena guna nama public class tu
        BookDate BD = new BookDate(days,checkIn,checkOut);
        //nak ambil dia bagi output , pakai display punya method
        BD.showBookingDate();
    
        double totalHotelPrice = selectedHotel.calcHotelTotPrice(BD.getDays());
        System.out.println("TOTAL PRICE:RM "+totalHotelPrice);

        System.out.println("\nDAYS: "+BD.getDays());
        System.out.println("CHECK-IN: "+BD.getCheckIn());
        System.out.println("CHECK-OUT: "+BD.getCheckOut());
    
        Scanner c = new Scanner(System.in);
    
        Transport [] Transports = 
        {
           new Motorcar("BIG CAR","ALZA",25.00,"/Hour"),
           new Motorcar("SMALL CAR","SAGA",20.00,"/Hour"),
           new Motorcycle("PREMIUM","VARIO",7.00,"/Hour"),
           new Motorcycle("LUXURY","VESPA",12.00,"/Hour")
        };
    
        System.out.println("\nTRANSPORT LIST: ");
                             //ni nama command , amek Transports sebab tu nama array kita 
        for (int j = 0; j < Transports.length; j++)
        {
           System.out.print((j+1) + ". ");
           Transports[j].DisplayInfo();
        }
    
        String choice = JOptionPane.showInputDialog("\nDO YOU WANT TO BOOK TRANSPORT AS WELL (YES/NO): ");
    
        if(choice.equalsIgnoreCase("YES"))
        {
           System.out.print("\nCHOOSE YOUR TRANSPORT(Only pick 1 transport per order): ");
           int chose = c.nextInt();
    
           Transport selectedTransport = Transports[chose-1];
           System.out.print("YOUR TRANSPORT IS: ");
           selectedTransport.DisplayInfo();
    
           int hour = Integer.parseInt(JOptionPane.showInputDialog(null,"HOW MANY HOURS WOULD YOU LIKE TO BOOK: "));
           String PickUp = JOptionPane.showInputDialog(null,"ENTER TIME OF PICK-UP IN 24H (HH : MM): ");
           String DropOff = JOptionPane.showInputDialog(null,"ENTER TIME OF DROP-OFF IN 24H (HH : MM): "); 
           
           BookTransportDate BTD = new BookTransportDate(hour,PickUp,DropOff);
           
           BTD.showBookingTransportDate();
     
           double totalTransportPrice = selectedTransport.calcTransportTotPrice(BTD.getHour());
           System.out.println("TOTAL PRICE:RM "+totalTransportPrice);
    
           System.out.println("\nHOURS: "+BTD.getHour());
           System.out.println("PICK-UP TIME: "+BTD.getPickUp());
           System.out.println("DROP-OFF TIME: "+BTD.getDropOff());
           
           GenerateReceipt GR = new GenerateReceipt(pd, selectedHotel, BD, selectedTransport, BTD, 0);
           GR.printReceipt();
           GR.saveToFile();
       }
       
       else
       {
           GenerateReceipt GR = new GenerateReceipt(pd, selectedHotel, BD, null, null,0);
           GR.printReceipt();
           GR.saveToFile();
       }
       
       GenerateReceipt.readReceipts();       
  }
    
}

   