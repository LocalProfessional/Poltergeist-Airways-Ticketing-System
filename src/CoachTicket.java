
/**
 * The CoachTicket class represents a Coach class ticket.
 * Coach passengers do not select a seat, but they can select their available options.
 */
public class CoachTicket extends Ticket {

    /**
     * The CoachTicket constructor sets the Coach class price and options.
     */
    public CoachTicket() {
        super("Coach", 10);
        this.optionalExtras = new String[]{"Carry-on Bag"}; // 1 carry-on bag is allowed, for an additional fee.
    }
}
