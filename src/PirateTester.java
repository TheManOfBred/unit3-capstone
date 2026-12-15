public class PirateTester {
   public static void main(String[] args) {
      Pet ap = new Pet();
      Pirate p1 = new Pirate();
      
      Pirate p2 = new Pirate(50, "Aaron", false, 100.5, ap);
      
      Pirate blackbeard = new Pirate(45, 10000.0);
      
      //pirateAge
      p1.setPirateAge(100);
      System.out.println(p1.getPirateAge());
      
      //pirateName
      p2.setPirateName("Yousif");
      System.out.println(p2.getPirateName());
      
      //wearsHat
      p2.setWearsHat(true);
      System.out.println(p2.getWearsHat());
      
      //lootValue
      blackbeard.setLootValue(5000000.75);
      System.out.println(blackbeard.getLootValue());
      
      //pet
      blackbeard.setPet(ap);
      System.out.println(blackbeard.getPet());
      
      //toString
      System.out.println(blackbeard);
   }
}