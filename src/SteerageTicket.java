public class SteerageTicket extends Ticket {

    public SteerageTicket() {
        super("Steerage", 5);
        this.optionalExtras = new String[] {"Carry-on Bag", "Hold Bag"}; // We at Poltergeist Airways are generous, so we allow Steerage passengers the option of both bringing a bag and holding it! (This was intentional)
    }
    
}
