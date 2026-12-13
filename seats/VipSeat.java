package seats;

import contracts.Bookable;

public class VipSeat extends Seat implements Bookable{
     
   public VipSeat(String seatNumber, String status) {
   super(seatNumber, status);
   }
   
   @Override 
   public double getPrice() {
   return 450.00;
   }
   
   @Override 
   public String getSeatType() {
   return "Vip";
   }
   
   @Override
   public void book() {
      setStatus("Booked");
   }  
   
   @Override
   public void cancel() {
      setStatus("Open");
   }  
  
}