/**
 * The CaptainTicket class represents a Captain class ticket.
 * Captain passengers have the pilot-in-command seat and their available options.
 */
public class CaptainTicket extends Ticket {

    /**
     * The CaptainTicket constructor sets the Captain class price and options.
     */
    public CaptainTicket() {
        super("Captain", 70);
        this.optionalExtras = new String[] {"YouTube"};
    }
    
}
