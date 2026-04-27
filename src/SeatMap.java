
import java.util.ArrayList;

/**
 * The SeatMap class keeps track of the plane's seat map.
 * It displays seats, checks whether seats are taken, and verifies which seats are valid for each class.
 */
public class SeatMap {

    private ArrayList<Ticket> ticketsBooked;

    /**
     * The SeatMap constructor uses the same ticket list as the booking system.
     * This lets the seat map check every ticket that has already been purchased.
     *
     * @param ticketsBooked the list of tickets that have been purchased
     */
    public SeatMap(ArrayList<Ticket> ticketsBooked) {
        this.ticketsBooked = ticketsBooked;
    }

    /**
     * The showSeatMap method displays the current plane seating layout.
     * Seats that have already been purchased are shown with X's.
     *
     * @param steerageBookings the number of Steerage tickets already purchased
     * @param coachBookings the number of Coach tickets already purchased
     * @param STEERAGE_CAPACITY the maximum number of Steerage tickets available
     * @param COACH_CAPACITY the maximum number of Coach tickets available
     */
    public void showSeatMap(int steerageBookings, int coachBookings, int STEERAGE_CAPACITY, int COACH_CAPACITY) {
        String firstClassSeat = seatTaken("FIRST") ? "[X]" : "[F]"; // Ternary operator. If the seat is taken, show "[X]". Otherwise, show "[F]"
        String captainSeat = seatTaken("CAPTAIN") ? "[X]" : "[C]";
        // I chose to show the how many tickets are available rather than how many were sold. I don't think a customer would care how many tickets we sold, but they might want to know how many are left. 
        System.out.println("Steerage tickets available: " + (STEERAGE_CAPACITY - steerageBookings)); 
        System.out.println("Coach tickets available: " + (COACH_CAPACITY - coachBookings));
        System.out.println();

        // The following outputs the map with the help of the seatFormat method
        System.out.println("  -----------------------**-----------");
        System.out.println("/ | " + seatFormat("F1") + " " + seatFormat("F2") + " " + seatFormat("F3") + " " + seatFormat("F4") + " " + seatFormat("F5") + " " + seatFormat("F6") + " " + seatFormat("F7"));
        System.out.println("/ | " + seatFormat("E1") + " " + seatFormat("E2") + " " + seatFormat("E3") + " " + seatFormat("E4") + " " + seatFormat("E5") + " " + seatFormat("E6") + " " + seatFormat("E7"));
        System.out.println(firstClassSeat + " | " + seatFormat("D1") + " " + seatFormat("D2") + " " + seatFormat("D3") + " " + seatFormat("D4") + " " + seatFormat("D5") + " " + seatFormat("D6") + " " + seatFormat("D7"));
        System.out.println(captainSeat + " | " + seatFormat("C1") + " " + seatFormat("C2") + " " + seatFormat("C3") + " " + seatFormat("C4") + " " + seatFormat("C5") + " " + seatFormat("C6") + " " + seatFormat("C7"));
        System.out.println("\\ | " + seatFormat("B1") + " " + seatFormat("B2") + " " + seatFormat("B3") + " " + seatFormat("B4") + " " + seatFormat("B5") + " " + seatFormat("B6") + " " + seatFormat("B7"));
        System.out.println("\\ | " + seatFormat("A1") + " " + seatFormat("A2") + " " + seatFormat("A3") + " " + seatFormat("A4") + " " + seatFormat("A5") + " " + seatFormat("A6") + " " + seatFormat("A7"));
        System.out.println("  -----------------------**-----------");

    }

    /**
     * The seatFormat method formats seat codes to be displayed in the seat map
     *
     * @param seatCode the seat to display
     * @return the formatted string for use on the map
     */
    private String seatFormat(String seatCode) {
        if (seatTaken(seatCode)) {
            return "[XX]";
        } else {
            return "[" + seatCode + "]";
        }
    }

    /**
     * The seatTaken method verifies whether a given seat is taken.
     *
     * @param seatCode the seat to check
     * @return true if the seat is taken, and false if not
     */
    public boolean seatTaken(String seatCode) {
        for (Ticket ticket : ticketsBooked) {
            if (seatCode.equals(ticket.getSeatCode())) {
                return true;
            }
        }
        // If the end of the ticketsBooked ArrayList is reached without returning, then the seat is open
        return false;
    }

    /**
     * The isBusinessSeat method checks whether a seat is allowed for Business class.
     *
     * @param seatCode the seat code entered by the user
     * @return true if the seat is a Business class middle seat, and false if not
     */
    public boolean isBusinessSeat(String seatCode) {
        return seatCode.matches("[BE][1-7]"); // Uses the .matches method built into the String class. Returns a boolean: true if the seat code matches the format of starting with B or E, and ending in 1 through 7.
    }

    /**
     * The isPremiumSeat method checks whether a seat is allowed for Premium class.
     * Premium passengers can choose middle seats only if they selected that option.
     *
     * @param seatCode the seat code entered by the user
     * @param newTicket the ticket currently being purchased
     * @return true if the seat is valid for Premium class, and false if not
     */
    public boolean isPremiumSeat(String seatCode, Ticket newTicket) {
        boolean regularPremiumSeat = seatCode.matches("[ACDF][1-7]"); // Using the .matches method, return true if the seat code starts in A, C, D or F and ends in 1 thorugh 7
        boolean middleSeat = seatCode.matches("[BE][1-7]");
        boolean middleSeatOptionSelected = newTicket.getSelectedOptions().contains("Middle Seat");

        return regularPremiumSeat || (middleSeat && middleSeatOptionSelected);
    }

    /**
     * The businessSeatAvailable method checks whether any Business class seat is open.
     *
     * @return true if at least one Business class seat is available, and false if not
     */
    public boolean businessSeatAvailable() {
        for (char row : new char[] {'B', 'E'}) {
            for (int number = 1; number <= 7; number++) {
                if(!seatTaken("" + row + number)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * The premiumSeatAvailable method checks whether any Premium class seat is open.
     * If the Middle Seat option was selected, the middle seats are included too.
     *
     * @param newTicket the ticket currently being purchased
     * @return true if at least one Premium class seat is available, and false if not
     */
    public boolean premiumSeatAvailable(Ticket newTicket) {
        for (char row : new char[] {'A', 'C', 'D', 'F'}) {
            for (int number = 1; number <= 7; number++) {
                if(!seatTaken("" + row + number)) {
                    return true;
                }
            }
        }

        if (newTicket.getSelectedOptions().contains("Middle Seat")) {
            for (char row : new char[] {'B', 'E'}) {
                for (int number = 1; number <= 7; number++) {
                    if(!seatTaken("" + row + number)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
