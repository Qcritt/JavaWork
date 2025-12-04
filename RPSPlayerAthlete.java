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
        System.out.print("Champion Name: " + szeth.getName()); //Print out Szeth's info
        System.out.println(" Team: " + szeth.getTeam());
        System.out.print("Challenger Name: " + jasnah.getName()); //Print out Jasnah's info
        System.out.println(" Team: " + jasnah.getTeam());
        
        // Time for them to compete!
        for (int i = 0; i < 10; i++) {
            if (szeth.defeats(jasnah)) {
            System.out.println(szeth.getName() + " wins!  Team " + szeth.getTeam() + " wins!");
            System.out.println(jasnah.getName() + " had " +  jasnah.getImplement() + " and " + szeth.getName() + " had " + szeth.getImplement());
        } else {
            if (jasnah.getImplement().equals(szeth.getImplement())) {
                System.out.println("Tie goes to the challenger!");
                System.out.println(jasnah.getName() + " had " +  jasnah.getImplement() + " and " + szeth.getName() + " had " + szeth.getImplement());
            } else {
                System.out.println(jasnah.getName() + " wins!  Team " + jasnah.getTeam() + " wins!");
                System.out.println(jasnah.getName() + " had " +  jasnah.getImplement() + " and " + szeth.getName() + " had " + szeth.getImplement());
            }
        }
        System.out.println("");
    }
    
}
}
