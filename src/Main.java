import java.util.Scanner;

 class HW01_RockPaperScissors {
     public static void main(String[] args) {
         Scanner in = new Scanner(System.in);
         String playerA = "";
         String playerB = "";

         System.out.print("Player A, enter your move (R, P, S): ");
         playerA = in.next();

         System.out.print("Player B, enter your move (R, P, S): ");
         playerB = in.next();

         if (playerA.equalsIgnoreCase(playerB)) {
             // Tie condition (handles S vs s, etc.)
             System.out.println(playerA + " vs " + playerB + " it's a Tie!");
         } else if (playerA.equalsIgnoreCase("R")) {
             if (playerB.equalsIgnoreCase("S")) {
                 System.out.println("Rock breaks Scissors. Player A wins!");
             } else { // Player B must be Paper
                 System.out.println("Paper covers Rock. Player B wins!");

             }
             if (playerA.equalsIgnoreCase("P")) {
                 if (playerB.equalsIgnoreCase("R")) {
                     System.out.println("Paper covers Rock. Player A wins!");
                 } else { // Player B must be Scissors
                     System.out.println("Scissors cuts Paper. Player B wins!");
                 }
             } else if (playerA.equalsIgnoreCase("S")) {
                 if (playerB.equalsIgnoreCase("P")) {
                     System.out.println("Scissors cuts Paper. Player A wins!");
                 } else { // Player B must be Rock
                     System.out.println("Rock breaks Scissors. Player B wins!");

                 }
             }
         }
     }
 }