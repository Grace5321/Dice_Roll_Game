import java.util.Scanner;
/**
 * Write a description of class Game_Arena here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Game_Arena
{
    // instance variables - replace the example below with your own
    private Dice dice1 = new Dice();
    private Dice dice2 = new Dice();
    private int player;
    private int computer;
    
    private int playerStreak = 0;
    private int computerStreak = 0;
    
    // Allows it to go again
    private String option;
    private boolean repeat = true;
    private Scanner sc = new Scanner(System.in);
    
    /**
     * CONSTRUCTOR
     */
    public Game_Arena()
    {
        System.out.println("-------Welcome to the dice arena-------");
    }
    /**
     * Tallys up the wins/draws/losses 
     */
    public void play()
    {
            while (repeat) {
            //Rolls for player  
            dice1.roll();
            dice2.roll();
            int player = dice1.getResult() + dice2.getResult();
            
            //Rolls for computer
            dice1.roll();
            dice2.roll();
            int computer = dice1.getResult() + dice2.getResult();
            
            //Shows results
            System.out.println("You have rolled: " + player);
            System.out.println("The computer rolled: " + computer);
            
            // Decides winner 
            if (player > computer) {
                playerStreak++;
                System.out.println("You win!");
            }else if (player == computer) {
                computerStreak++;
                playerStreak++;
                System.out.println("Both players win!");
            }else{
                computerStreak++;
                System.out.println("Computer wins!");
            }
            
            //Shows score 
            System.out.println("The computer has won : " + computerStreak);
            System.out.println("You have won : " + playerStreak);
            
            //Asks the user to repeat 
            System.out.println("Would you like to play again(y/n)?");
            option = sc.nextLine().toLowerCase(); //reads the line of user input
            
            if (option.equals("n")){
                System.out.println("Goodbye");
                repeat = false;
            }else if (option.equals("y")){
                System.out.println("Very well, best of luck.");
                System.out.println(" ");
            }else{
                System.out.println("Please enter (y/n)");
                // How do i make it not fully repeat after this 
            }
        }
    }
}
