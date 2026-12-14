public class Pet {
   private String species;
   private String petName;
   
   public Pet() {
      this.species = "Parrot";
      this.petName = "Polly";
   }
   public Pet(String species, String petName) {
      this.species = species;
      this.petName = petName;
   }
   
   public String toString() {
      String returnString = "";
      returnString += "Pet's species: " + species;
      returnString += "\nPet's name: " + petName;
      return returnString;
   }
}