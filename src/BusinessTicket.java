
public class BusinessTicket extends Ticket {

    public BusinessTicket() {
        super("Business", 20);
        this.optionalExtras = new String[]{"Additional Carry-on"};
    }
}
