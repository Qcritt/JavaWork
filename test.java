import java.util.ArrayList;

public @interface test {
    public class Athlete {
   // instance variables that represent the athlete's name and team
    private String name;
    private String teamName;
    // arraylist to hold the weapons that will be used (sort of a bag)
    private ArrayList<String> weapons;

    public Athlete (){
      weapons = new ArrayList<String>();
    }
    // constructor that initializes the name and team of the competitor 
    public Athlete(String name, String team) { 
    this.name = name;
    this.teamName = team;
 }
//// Need to add the setter methods 
   public void setName(String n) {
      this.name = n;
   }
   public void setTeam(String t) {
      this.teamName = t;
   }
   public String getName() {
    return this.name;
   }
   public String getTeam() {
    return this.teamName;
   }
   // toString that returns the players name and team name 
   public String toString() { 
    return this.name + " " + this.teamName;
   }
// defeats method- needs a 4th field to store the wepons that they both use
   public boolean defeats(Athlete opponent) {
     String myWeapon = weapons.remove(0); //  remove will  remove the weapon from the weapons bag
     String hisWeapon = opponent.weapons.remove(0);
      if (myWeapon.equals("rock") && hisWeapon.equals("scissors")){
         return true;
      }

      else if (myWeapon.equals("scissors")&& hisWeapon.equals("paper")) {
         return true;
      }

      else if (myWeapon.equals("paper")&& hisWeapon.equals("rock")) {
         return true;
      }

      else {
         return false;
      }
   }
      //  an equips method needed to equip weapons into the stash
      public void equip(String weapon){
         weapons.add(weapon); 
      }

      public String getImplement(){
         return weapons.remove(0);
      }
}

public class RPSPlayerAthlete {
    public static void main(String[] args) throws Exception {
        // Player names taken from characters in The Stormlight Archives, by Brandon Sanderson
        // Copyright 2010, 2014, 2017, 2020
        //Szeth is from team Shin
        Athlete szeth = new Athlete("Szeth","Shin"); 
        String[] sArray = {"rock","rock","rock","rock","paper","paper","paper",
        "scissors","scissors","scissors"};  //These are Szeth's "forces"
        for (int i=0; i<10; i++) 
            szeth.equip(sArray[i]);  //Add Szeth's weapons to his bag  
        
            //Jasnah is from team Alethi
        Athlete jasnah = new Athlete("Jasnah","Alethi"); //Jasnah is from team Alethi
        String[] jArray = {"scissors","scissors","scissors","scissors","paper","paper","paper","rock","rock","rock"}; // Jasnah's forces
        
        for (int i=0; i<10; i++)
            jasnah.equip(jArray[i]);  //Add Jasnah's weapons to her bag
        
        // List the competitors
        System.out.println("Champion " + szeth); //Print out Szeth's info
        System.out.println("Challenger " + jasnah); //Print out Jasnah's info
        
        // Time for them to compete!
        for (int i = 0; i < 10; i++) {
            if (szeth.defeats(jasnah)) {
            System.out.println(szeth.getName() + " wins!  Team " + szeth.getTeam() + " wins!");
        } else {
            if (jasnah.getImplement().equals(szeth.getImplement())) {
                System.out.println("Tie goes to the challenger!");
            } else {
                System.out.println(jasnah.getName() + " wins!  Team " + jasnah.getTeam() + " wins!");
            }
        }
    }
    
}
}

    
}
