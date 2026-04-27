
public class CoachTicket extends Ticket {

    public CoachTicket() {
        super("Coach", 10);
        this.optionalExtras = new String[]{"Carry-on Bag"}; // 1 carry-on bag is allowed, for an additional fee.
    }
}
