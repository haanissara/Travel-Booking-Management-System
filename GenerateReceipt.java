import javax.swing.*;
import java.io.*;

public class GenerateReceipt
{ 
   private PersonalData pd;
   private Hotel h;
   private BookDate bd;
   private Transport t;
   private BookTransportDate btd;
   private double grandTotal;
   private static int receiptCounter = loadCounter();
   
   public GenerateReceipt(PersonalData pd, Hotel h, BookDate bd, Transport t, BookTransportDate btd,double gt)
   {
     this.pd = pd;
     this.h = h;
     this.bd = bd;
     this.t = t;
     this.btd = btd;
     grandTotal = gt;
   }
   
   public double getGrandTotal()
   {
     return grandTotal;
   }

   public void printReceipt()
   {
      double totalHotel = h.calcHotelTotPrice(bd.getDays());
      grandTotal = totalHotel;
      
      String receipt = "==========================RECEIPT=========================\n"
         +"CUSTOMER NAME: "+pd.getName()+"\n"
         +"AGE: "+pd.getAge()+"\n"
         +"PHONE NUMBER: "+pd.getPnumber()+"\n\n"
         +"HOTEL: "+h.getName()+" ("+h.getLocation()+")\n"
         +"CHECK-IN: "+bd.getCheckIn()+"\n"
         +"CHECK-OUT: "+bd.getCheckOut()+"\n"
         +"HOTEL TOTAL:RM "+h.calcHotelTotPrice(bd.getDays())+"\n\n";
         
      if(t !=  null& btd != null)
      {  
         double totalTransport =  t.calcTransportTotPrice(btd.getHour());
         grandTotal  += totalTransport;
         
         receipt +="TRANSPORT: "+t.getTbrand()+"\n"
                 +"PICK-UP: "+btd.getPickUp()+"\n"
                 +"DROP-OFF: "+btd.getDropOff()+"\n"
                 +"TRASNPORT TOTAL:RM "+t.calcTransportTotPrice(btd.getHour())+"\n\n";
      }
      
      else
      {
        receipt += "TRANSPORT: NOT BOOKED\n\n";
      }
      
      receipt += "GRAND TOTAL:RM "+grandTotal
              +"\n========================================================";    
         
      JOptionPane.showMessageDialog(null,receipt, "RECEIPT", JOptionPane.INFORMATION_MESSAGE);
   }
    
   public String FormatReceipt()
   {
      String receipt = "\nCUSTOMER NAME: " + pd.getName() +
                     "\nHOTEL NAME: " + h.getName() + " at " + h.getLocation();

      if (t != null)
      { // kalau transport booked
          receipt += "\nTRANSPORT: " + t.getTbrand();
      }
      
      else 
      { // kalau transport tak booked
        receipt += "\nTRANSPORT: NOT BOOKED";
      }

      receipt += "\nTOTAL PAYMENT: RM " + grandTotal;

      return receipt;
   }
    
  public void saveToFile()
  {
      try {
             receiptCounter++;
             FileWriter fw = new FileWriter ("C:\\Users\\USER\\OneDrive\\Documents\\receipts.txt", true);
             fw.write("\nReceipt " +receiptCounter+FormatReceipt()+ "\n");
             fw.close();
             
             saveCounter(receiptCounter);
             System.out.println("Receipt saved successfully.");
          } catch (IOException e) 
          {
             System.out.println("\nERROR SAVING RECEIPT.");
          }
  }
    
  public static void readReceipts()
  {
      try {
             BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\USER\\OneDrive\\Documents\\receipts.txt"));
             String line;
             while((line = br.readLine()) != null)
             {
                  System.out.println(line);
             }
             br.close();
          } catch (IOException e)
          {
             System.out.println("\nERROR READING RECEIPTS. ");
          }
  }
  
  public static int loadCounter()
  {
     try {
            BufferedReader br = new BufferedReader (new FileReader("C:\\Users\\USER\\OneDrive\\Documents\\counter.txt"));
            int counter = Integer.parseInt(br.readLine());
            br.close();
            return counter;
         }  catch (Exception e)
         {
            return 0;//kalau file takjumpa auto mula dari 0
         }
  }
  
  public static void saveCounter(int counter)
  {
     try {
           FileWriter fw = new FileWriter("C:\\Users\\USER\\OneDrive\\Documents\\counter.txt");
           fw.write(String.valueOf(counter));
           fw.close();
         } catch (IOException e)
         {
           System.out.println("ERROR SAVING COUNTER> ");
         }
  }
}
         
