
public class PremiumTicket extends Ticket {

    public PremiumTicket() {
        super("Premium", 30);
        this.optionalExtras = new String[]{"Additional Carry-on", "Middle Seat"};
    }
}
