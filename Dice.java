
/**
 * Write a description of class Dice here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Dice
{
    // instance variables - replace the example below with your own
    private final int SIDES = 6;
    private int face;
    
    /**
     * Constructor for objects of class Dice
     */
    public Dice()
    {
        // initialise instance variables
        this.roll();
    }
    
    /**
     * Calculates what the dice head is 
     */
    public void roll() {
       face = (int) (Math.random() * SIDES) + 1; 
       // +1 because it starts at 0, and you can't roll a 0 
    }
    
    /**
     * Getter for dice roll
     */
    public int getResult() {
        return this.face;
    }
}
