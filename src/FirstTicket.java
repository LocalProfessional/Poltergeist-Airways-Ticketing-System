/**
 * The FirstTicket class represents a First class ticket.
 * First passengers have the First class seat and their available options.
 */
public class FirstTicket extends Ticket {

    /**
     * The FirstTicket constructor sets the First class price and options.
     */
    public FirstTicket() {
        super("First", 50);
        this.optionalExtras = new String[] {"Yoke", "Rudder Pedals"}; // I chose to split the yoke and rudder pedals into two separate options so we can make more money!
    }
}
