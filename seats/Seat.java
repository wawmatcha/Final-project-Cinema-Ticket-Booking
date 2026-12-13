package seats;

public abstract class Seat {
   private String seatNumber;
   private String status;
     
   public Seat(String seatNumber, String status) {
   this.seatNumber = seatNumber;
   this.status = status;
   }
   
   public String getSeatNumber() {
   return seatNumber;
   }
   
   public String getStatus() {
   return status;
   }
   
   public void setStatus(String status) {
   this.status = status;
   }
   
   public abstract double getPrice();
   public abstract String getSeatType();
}