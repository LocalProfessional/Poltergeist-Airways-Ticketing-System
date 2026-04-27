
import java.util.ArrayList;
/**
 * The SeatMap class handles the airplane seating layout used by the booking system.
 * 
 * SeatMap displays the current seat map, marks purchased seats, checks whether
 * a requested seat is already taken, and validates which seats are allowed for
 * Business and Premium passengers.
 * 
 * April 26th, 2026
 */
public class SeatMap {

    private final String GREEN = "\033[32m";
    private final String RED = "\033[31m";
    private final String DEFAULT_COLOR = "\033[0m";
    private ArrayList<Ticket> ticketsBooked;

    public SeatMap(ArrayList<Ticket> ticketsBooked) {
        this.ticketsBooked = ticketsBooked;
    }

    public void showSeatMap(int steerageBookings, int coachBookings, int STEERAGE_CAPACITY, int COACH_CAPACITY) {
        String firstClassSeat = seatTaken("FIRST") ? unavailableSeat("[X]") : availableSeat("[F]"); // Ternary operator. If the seat is taken, show "[X]". Otherwise, show "[F]"
        String captainSeat = seatTaken("CAPTAIN") ? unavailableSeat("[X]") : availableSeat("[C]");
        System.out.println("------------- Seat Map -------------");
        // I chose to show how many tickets are available rather than how many were sold.
        // I don't think a customer would care how many tickets we sold, but they might want to know how many are left.
        System.out.println("Steerage tickets available: " + (STEERAGE_CAPACITY - steerageBookings));
        System.out.println("Coach tickets available: " + (COACH_CAPACITY - coachBookings));
        System.out.println();

        // The following outputs the map with the help of the seatFormat method
        System.out.println("    -----------------------**-----------");
        System.out.println("  / | " + seatFormat("F1") + " " + seatFormat("F2") + " " + seatFormat("F3") + " " + seatFormat("F4") + " " + seatFormat("F5") + " " + seatFormat("F6") + " " + seatFormat("F7"));
        System.out.println(" /  | " + seatFormat("E1") + " " + seatFormat("E2") + " " + seatFormat("E3") + " " + seatFormat("E4") + " " + seatFormat("E5") + " " + seatFormat("E6") + " " + seatFormat("E7"));
        System.out.println(firstClassSeat + " | " + seatFormat("D1") + " " + seatFormat("D2") + " " + seatFormat("D3") + " " + seatFormat("D4") + " " + seatFormat("D5") + " " + seatFormat("D6") + " " + seatFormat("D7"));
        System.out.println(captainSeat + " | " + seatFormat("C1") + " " + seatFormat("C2") + " " + seatFormat("C3") + " " + seatFormat("C4") + " " + seatFormat("C5") + " " + seatFormat("C6") + " " + seatFormat("C7"));
        System.out.println(" \\  | " + seatFormat("B1") + " " + seatFormat("B2") + " " + seatFormat("B3") + " " + seatFormat("B4") + " " + seatFormat("B5") + " " + seatFormat("B6") + " " + seatFormat("B7"));
        System.out.println("  \\ | " + seatFormat("A1") + " " + seatFormat("A2") + " " + seatFormat("A3") + " " + seatFormat("A4") + " " + seatFormat("A5") + " " + seatFormat("A6") + " " + seatFormat("A7"));
        System.out.println("    -----------------------**-----------");
        System.out.println("------------------------------------");

    }

    private String seatFormat(String seatCode) {
        if (seatTaken(seatCode)) {
            return unavailableSeat("[XX]");
        } else {
            return availableSeat("[" + seatCode + "]");
        }
    }

    private String availableSeat(String seatText) {
        return GREEN + seatText + DEFAULT_COLOR;
    }

    private String unavailableSeat(String seatText) {
        return RED + seatText + DEFAULT_COLOR;
    }

    public boolean seatTaken(String seatCode) {
        for (Ticket ticket : ticketsBooked) {
            if (seatCode.equals(ticket.getSeatCode())) {
                return true;
            }
        }
        // If the end of the ticketsBooked ArrayList is reached without returning, then the seat is open
        return false;
    }

    public boolean isBusinessSeat(String seatCode) {
        return isMiddleSeat(seatCode); // Reuses the middle-seat validator for Business class seats.
    }

    public boolean isPremiumSeat(String seatCode) {
        boolean regularPremiumSeat = seatCode.matches("[ACDF][1-7]"); // Returns true if the seat code starts with A, C, D, or F and ends in 1 through 7.
        boolean middleSeat = isMiddleSeat(seatCode);

        return regularPremiumSeat || middleSeat;
    }

    public boolean isMiddleSeat(String seatCode) {
        return seatCode.matches("[BE][1-7]");
    }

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

    public boolean premiumSeatAvailable() {
        for (char row : new char[] {'A', 'C', 'D', 'F'}) {
            for (int number = 1; number <= 7; number++) {
                if(!seatTaken("" + row + number)) {
                    return true;
                }
            }
        }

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
     * The anyPremiumSeatAvailable method checks whether Premium has any possible seat
     * left before the passenger has selected options.
     *
     * @return true if at least one Premium-selectable seat is available, and false if not
     */
    public boolean anyPremiumSeatAvailable() {
        for (char row : new char[] {'A', 'B', 'C', 'D', 'E', 'F'}) {
            for (int number = 1; number <= 7; number++) {
                if(!seatTaken("" + row + number)) {
                    return true;
                }
            }
        }

        return false;
    }
}
