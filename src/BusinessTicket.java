
/**
 * The BusinessTicket class represents a Business class ticket.
 * Business passengers can choose middle seats and can select their available options.
 */
public class BusinessTicket extends Ticket {

    /**
     * The BusinessTicket constructor sets the Business class price and options.
     */
    public BusinessTicket() {
        super("Business", 20);
        this.optionalExtras = new String[]{"Additional Carry-on"};
    }
}
