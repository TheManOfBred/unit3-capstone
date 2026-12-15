public class Pirate {
//instance variables
   private int pirateAge;
   private String pirateName;
   private boolean wearsHat;
   private double lootValue;
   
   private Pet pet;
   private static int numPirates = 0;
   
   //no arg constructor
   public Pirate() {
      pirateAge = 40;
      pirateName = "Pirate Placeholder";
      wearsHat = true;
      lootValue = 5000.0;
      numPirates++;
   }
   
   //all arg constructor
   public Pirate(int pirateAge, String pirateName, boolean wearsHat, double lootValue, Pet pet) {
      this.pirateAge = pirateAge;
      this.pirateName = pirateName;
      this.wearsHat = wearsHat;
      this.lootValue = lootValue;
      this.pet = pet;
      numPirates++;
   }
   
   //blackbeard constructor
   public Pirate(int pirateAge, double lootValue) {
      this.pirateAge = pirateAge;
      this.pirateName = "Blackbeard";
      this.wearsHat = true;
      this.lootValue = lootValue;
      this.pet = new Pet("Parrot", "Pepe");
      numPirates++;
   }
   public static int getNumPirates() {
      return numPirates;
   }
   //age methods
   public int getPirateAge() {
      return pirateAge;
   }
   public void setPirateAge(int age) {
      pirateAge = age;
   }
   
   //name methods
   public String getPirateName() {
      return pirateName;
   }
   public void setPirateName(String name) {
      pirateName = name;
   }
   
   //hat methods
   public boolean getWearsHat() {
      return wearsHat;
   }
   public void setWearsHat(boolean hat) {
      wearsHat = hat;
   }
   
   //loot methods
   public double getLootValue() {
      return lootValue;
   }
   public void setLootValue(double loot) {
      lootValue = loot;
   }
   
   //pet methods
   public Pet getPet() {
      return pet;
   }
   public void setPet(Pet pet) {
      this.pet = pet;
   }
   
   //toString
   public String toString() {
      String returnString;
      returnString = "Pirate's age: " + pirateAge;
      returnString += "\nPirate's name: " + pirateName;
      returnString += "\nWears a hat? " + wearsHat;
      returnString += "\nPirate's loot value: " + lootValue;
      return returnString;
   }
}