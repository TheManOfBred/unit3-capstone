public class PirateTester {
   public static void main(String[] args) {
      Pet ap = new Pet();
      Pirate p1 = new Pirate();
      
      Pirate p2 = new Pirate(50, "Aaron", false, 100.5, ap);
      
      Pirate blackbeard = new Pirate(45, 10000.0);
   }
}