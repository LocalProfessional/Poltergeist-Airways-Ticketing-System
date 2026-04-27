import java.util.List;
import java.util.ArrayList;

/**
 * The Ticket class is an abstract class representing an airline ticket.
 * It serves as the basis for the different passenger class tickets.
 *
 * April 17th, 2026
 *
 * @author Ahmad Saleh
 */
public abstract class Ticket {
    // These fees are mandatory for all tickets. They are protected to allow subclasses to access them.

    protected final int BOARDING_FEE = 500; // Herding passengers is lots of work!

    protected final int OXYGEN_FEE = 1000; // Oxygen is expensive, especially at high altitudes.

    protected final int VALUE_TAX = 1500; // There is lots of value in flying with us.

    protected final int OPTION_FEE = 100;

    protected String passengerClass;

    protected int classPrice;

    protected String[] optionalExtras; // This will be defined by subclasses to specify the options available for that class.

    protected List<String> selectedOptions;

    protected String seatCode;

    public Ticket(String passengerClass, int classPrice) {
        this.passengerClass = passengerClass;
        this.classPrice = classPrice;
        this.selectedOptions = new ArrayList<>();
        this.seatCode = null; // Seat code is null until assigned as needed. 
    }

    public String getPassengerClass() {
        return passengerClass;
    }

    public int getClassPrice() {
        return classPrice;
    }

    public String getSeatCode() {
        return seatCode;
    }

    public void setSeatCode(String seatCode) {
        this.seatCode = seatCode;
    }

    public String[] getOptions() {
        return optionalExtras;
    }

    public List<String> getSelectedOptions() {
        return selectedOptions;
    }

    public void addOption(String option) {
        selectedOptions.add(option);
    }

    public int calculateTotalPrice() {
        int totalPrice = classPrice + BOARDING_FEE + OXYGEN_FEE + VALUE_TAX;
        totalPrice += selectedOptions.size() * OPTION_FEE;
        return totalPrice;
    }
}
