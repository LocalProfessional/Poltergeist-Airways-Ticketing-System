
public class PremiumTicket extends Ticket {

    public PremiumTicket() {
        super("Premium", 30);
        this.optionalExtras = new String[]{"Additional Carry-on"}; // I chose to add the Additional Carry-on option for Premium passengers. If Business passengers can pay for one, so can Premium passengers!
    }
}
