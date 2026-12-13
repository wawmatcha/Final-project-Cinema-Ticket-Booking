package cinema;

public class Movie {
   private String title;
   private String genre;
   private String rating;
   private String[] showtimes;

   public Movie(String title, String genre, String rating, String[] showtimes) {
   this.title = title;
   this.genre = genre;
   this.rating = rating;
   this.showtimes = showtimes;
   }

   public String getTitle() {
   return title;
   }

   public String getGenre() {
   return genre;
   }

   public String getRates() {
   return rating;
   }

   public String[] getShowtimes() {
   return showtimes;
   }
}