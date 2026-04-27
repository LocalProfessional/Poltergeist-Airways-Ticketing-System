/**
 * The SteerageTicket class represents a Steerage class ticket.
 * Steerage passengers do not select a seat, but they can select their available options.
 */
public class SteerageTicket extends Ticket {

    /**
     * The SteerageTicket constructor sets the Steerage class price and options.
     */
    public SteerageTicket() {
        super("Steerage", 5);
        this.optionalExtras = new String[] {"Carry-on Bag", "Hold Bag"}; // We at Poltergeist Airways are generous, so we allow Steerage passengers the option of both bringing a bag and holding it! (This was intentional)
    }
    
}
