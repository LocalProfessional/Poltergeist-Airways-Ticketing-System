
/**
 * CS 2336
 *
 * Poltergeist Airways Ticketing System
 * The Main class starts the ticketing system.
 *
 * April 17th, 2026
 *
 * @author Ahmad Saleh
 */
public class Main {

    /**
     * The Main constructor is private because this class only starts the program.
     */
    private Main() {
    }

    /**
     * The main method creates a BookingSystem object and starts the program.
     *
     * @param args command line arguments, which are not used by this program
     * @throws Exception if the program runs into an unexpected error
     */
    public static void main(String[] args) throws Exception {
        BookingSystem system = new BookingSystem();
        system.run();
    }

}
