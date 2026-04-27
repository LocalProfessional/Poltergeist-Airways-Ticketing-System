
/**
 * CS 2336
 *
 * Poltergeist Airways Ticketing System
 * 
 * Main simply creates a {@link BookingSystem} object and uses the
 * {@link BookingSystem#run()} method. The majority of the program logic is
 * shared between the {@link BookingSystem} and {@link SeatMap} classes.
 *
 * April 17th, 2026
 *
 * @author Ahmad Saleh
 */
public class Main {

    public static void main(String[] args) throws Exception {
        BookingSystem system = new BookingSystem(); 
        system.run();
    }

}
