public class FirstTicket extends Ticket {

    public FirstTicket() {
        super("First", 50);
        this.optionalExtras = new String[] {"Yoke", "Rudder Pedals"}; // I chose to split the yoke and rudder pedals into two separate options so we can make more money!
    }
}
