package seats;

import contracts.Bookable;

public class RegularSeat extends Seat implements Bookable {
     
   public RegularSeat(String seatNumber, String status) {
   super(seatNumber, status);
   }
   
   @Override 
   public double getPrice() {
   return 250.00;
   }
   
   @Override 
   public String getSeatType() {
   return "Regular";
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