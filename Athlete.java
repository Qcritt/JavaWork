import java.util.ArrayList;
// creating a competitor class named Athlete to compete in rock,paper, scissors game
public class Athlete {
   // instance variables that represent the athlete's name and team
    private String name;
    private String teamName;
    // arraylist to hold the weapons that will be used (sort of a bag)
    private ArrayList<String> weapons;

    public Athlete (){
      weapons = new ArrayList<String>();
    }

    // constructor that initializes all varaibles needed such as the athlete's name, team, and weapons bag
    public Athlete(String name, String team) { 
    this.name = name;
    this.teamName = team;
    this.weapons = new ArrayList<String>();
    }


   // setter methods to set the name and team name of the athlete
   public void setName(String n) {
      this.name = n;
   }
   public void setTeam(String t) {
      this.teamName = t;
   }


   // getter methods that returns the athletes name and team name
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

   // defeats method that returns a boolean expression that represents wether or not the athlete's weapon defeats the opponents weapons
   public boolean defeats(Athlete opponent) {
      // varaibles to hold and store the weapon that is being used for that round
     // remove will remove the weapon from the weapons bag
     String myWeapon = weapons.remove(0); 
     String hisWeapon = opponent.weapons.remove(0); 
     boolean won = true; 
      
      if (myWeapon.equals(hisWeapon)) {
         return false;
      }

      if (myWeapon.equals("rock") && hisWeapon.equals("scissors")) {
         return won;
      }

      else if (myWeapon.equals("scissors")&& hisWeapon.equals("paper")) {
         return won;
      }

      else if (myWeapon.equals("paper")&& hisWeapon.equals("rock")) {
         return won;
      }

      else {
         return false;
      }
   }
   
      // equips method needed to equip weapons into the stash
      public void equip(String weapon){
         weapons.add(weapon); 
      }

      // returns the weapon that is being used at that time
      public String getImplement(){
         return weapons.remove(0);
      }
   }
