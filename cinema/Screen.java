package cinema;

public class Screen {
   private String name;
   private double extraCharge;

   public Screen(String name, double extraCharge) {
   this.name = name;
   this.extraCharge = extraCharge;
   }

   public String getName() {
   return name;
   }

   public double getExtraCharge() {
   return extraCharge;
   }

   public double computeTotal(double seatPrice) {
   return seatPrice + extraCharge;
   }
}