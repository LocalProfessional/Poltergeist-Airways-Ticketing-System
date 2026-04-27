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

    /**
     * The BOARDING_FEE field stores the mandatory boarding plane fee.
     */
    protected final int BOARDING_FEE = 500; // Herding passengers is lots of work!

    /**
     * The OXYGEN_FEE field stores the mandatory oxygen fee.
     */
    protected final int OXYGEN_FEE = 1000; // Oxygen is expensive, especially at high altitudes.

    /**
     * The VALUE_TAX field stores the mandatory value added tax.
     */
    protected final int VALUE_TAX = 1500; // There is lots of value in flying with us.

    /**
     * The OPTION_FEE field stores the price of each selected option.
     */
    protected final int OPTION_FEE = 100;

    /**
     * The passengerClass field stores the class name for the ticket.
     */
    protected String passengerClass;

    /**
     * The classPrice field stores the base price for the ticket class.
     */
    protected int classPrice;

    /**
     * The optionalExtras field stores the options available for the ticket class.
     */
    protected String[] optionalExtras; // This will be defined by subclasses to specify the options available for that class.

    /**
     * The selectedOptions field stores the options selected by the passenger.
     */
    protected List<String> selectedOptions;

    /**
     * The seatCode field stores the assigned seat code when the ticket has a seat.
     */
    protected String seatCode;

    /**
     * The Ticket constructor sets the passenger class and base class price.
     * The selected options list starts empty, and the seat code starts as null
     * until a ticket needs a seat assigned.
     *
     * @param passengerClass the passenger class for this ticket
     * @param classPrice the base price for this ticket class
     */
    public Ticket(String passengerClass, int classPrice) {
        this.passengerClass = passengerClass;
        this.classPrice = classPrice;
        this.selectedOptions = new ArrayList<>();
        this.seatCode = null; // Seat code is null until assigned as needed. 
    }

    /**
     * The getPassengerClass method returns the passenger class for this ticket.
     *
     * @return the passenger class name
     */
    public String getPassengerClass() {
        return passengerClass;
    }

    /**
     * The getClassPrice method returns the base price for this ticket.
     *
     * @return the base class price
     */
    public int getClassPrice() {
        return classPrice;
    }

    /**
     * The getSeatCode method returns the assigned seat code.
     *
     * @return the seat code, or null if the ticket does not have a seat
     */
    public String getSeatCode() {
        return seatCode;
    }

    /**
     * The setSeatCode method assigns a seat code to this ticket.
     *
     * @param seatCode the seat code being assigned
     */
    public void setSeatCode(String seatCode) {
        this.seatCode = seatCode;
    }

    /**
     * The getOptions method returns the optional extras available for this ticket.
     *
     * @return the array of options for this ticket class
     */
    public String[] getOptions() {
        return optionalExtras;
    }

    /**
     * The getSelectedOptions method returns the options selected by the passenger.
     *
     * @return the list of selected options
     */
    public List<String> getSelectedOptions() {
        return selectedOptions;
    }

    /**
     * The addOption method adds one selected option to this ticket.
     *
     * @param option the option selected by the passenger
     */
    public void addOption(String option) {
        selectedOptions.add(option);
    }

    /**
     * The calculateTotalPrice method calculates the final ticket price.
     * This includes the class price, all selected options, and the mandatory fees.
     *
     * @return the total ticket price
     */
    public int calculateTotalPrice() {
        int totalPrice = classPrice + BOARDING_FEE + OXYGEN_FEE + VALUE_TAX;
        totalPrice += selectedOptions.size() * OPTION_FEE;
        return totalPrice;
    }
}
