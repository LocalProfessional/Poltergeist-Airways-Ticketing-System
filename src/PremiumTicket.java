
/**
 * The PremiumTicket class represents a Premium class ticket.
 * Premium passengers can choose aisle or window seats, and middle seats if that option is selected.
 */
public class PremiumTicket extends Ticket {

    /**
     * The PremiumTicket constructor sets the Premium class price and options.
     */
    public PremiumTicket() {
        super("Premium", 30);
        // I chose to add the Additional Carry-on option for Premium passengers. If Business passengers can pay, so can they! 
        this.optionalExtras = new String[]{"Additional Carry-on", "Middle Seat"};
    }
}
