
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class BookingSystem {

    private final Scanner scnr = new Scanner(System.in);
    private ArrayList<Ticket> ticketsBooked = new ArrayList<>();
    private int steerageBookings = 0;
    private int coachBookings = 0;
    private final int STEERAGE_CAPACITY = 493;
    private final int COACH_CAPACITY = 200;
    private final int BUSINESS_CAPACITY = 14;
    private final int PREMIUM_CAPACITY = 28;
    private final int FIRST_CAPACITY = 1;
    private final int CAPTAIN_CAPACITY = 1;
    private boolean running = true;

    public void run() {

        do {
            clrScreen();
            System.out.println("Thank you for choosing Poltergeist Airways!");
            mainMenu();

            if (running) {
                pause();
            }

        } while (running);

    }

    public void clrScreen() {
        System.out.println("\033[2J\033[1;1H");
    }

    public void printTime() {
        LocalTime now = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
        String theTime = now.format(formatter);
        System.out.println(theTime);
    }

    public void mainMenu() {
        System.out.println("MAIN MENU");
        System.out.println("1. Book a flight"); // "Add a ticket"
        System.out.println("2. Check flight status"); // Display seat map
        System.out.println("3. Exit" + "\n");
        int choice = getMenuChoice();

        switch (choice) {
            case 1:
                addNewTicket();
                break;
            case 2:
                showSeatMap();
                break;
            case 3:
                clrScreen();
                System.out.println("Thank you for flying Poltergeist Airways!");
                running = false;
                break;
        }
    }

    /**
     * Handles user input for mainMenu
     */
    public int getMenuChoice() {
        while (true) {
            System.out.print("Enter here: ");
            String userInput = scnr.nextLine().strip();
            try {
                int choice = Integer.parseInt(userInput);
                if (1 <= choice && choice <= 3) {
                    return choice;
                } else {
                    System.out.println("Please enter 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Can't you read? Choose 1, 2, or 3.\nAt Poltergeist Airways, we believe in excellent customer service.");
            }
        }
    }

    private void addNewTicket() {
        clrScreen();
        pickFlight();
        int classChoice = getClassChoice();
        Ticket newTicket;
        switch (classChoice) {
            case 1:
                if (steerageBookings >= STEERAGE_CAPACITY) {
                    System.out.println("Sorry, Steerage is sold out.");
                    return;
                }
                newTicket = new SteerageTicket();
                break;
            case 2:
                if (coachBookings >= COACH_CAPACITY) {
                    System.out.println("Sorry, Coach is sold out.");
                    return;
                }
                newTicket = new CoachTicket();
                break;
            case 3:
                newTicket = new BusinessTicket();
                break;
            case 4:
                newTicket = new PremiumTicket();
                break;
            case 5:
                newTicket = new FirstTicket();
                break;
            case 6:
                newTicket = new CaptainTicket();
                break;
            default:
                return;

        }
        pickOptions(newTicket);

        if (!pickSeat(newTicket)) {
            return; // For classes who don't get to pick seats
        }

        ticketsBooked.add(newTicket);
        if (newTicket instanceof SteerageTicket) {
            steerageBookings++;
        } else if (newTicket instanceof CoachTicket) {
            coachBookings++;
        }

        System.out.println("Thank you for flying Poltergeist Airways!");
        printReceipt(newTicket);
    }

    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scnr.nextLine();
    }

    public int pickFlight() {
        System.out.print("\nEnter a destination to search your options: ");
        scnr.nextLine();// At Poltergeist Airways, we don't believe passengers like choice. That's why we only offer one flight, which is given no matter what is entered here.
        System.out.println("SEARCH RESULTS:");
        System.out.println("1. Poltergeist Airways Flight 1282");
        while (true) {
            System.out.print("Enter your choice: ");
            String userInput = scnr.nextLine().strip();
            try {
                int choice = Integer.parseInt(userInput);
                if (choice == 1) {
                    return choice;
                } else {
                    System.out.println("Please select an available choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please select an available choice");
            }
        }
    }

    public int getClassChoice() {
        while (true) {
            System.out.println("Please choose your travel class:");
            System.out.println("1. Steerage");
            System.out.println("2. Coach");
            System.out.println("3. Business");
            System.out.println("4. Premium");
            System.out.println("5. First");
            System.out.println("6. Captain");
            System.out.print("\nEnter here: ");
            String userInput = scnr.nextLine().strip();
            try {
                int choice = Integer.parseInt(userInput);
                if (1 <= choice && choice <= 6) {
                    return choice;
                } else {
                    System.out.println("Please select an available choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please select an available choice");
            }
        }
    }

    private void pickOptions(Ticket newTicket) {
        String[] options = newTicket.getOptions();

        if (options == null || options.length == 0) {
            return;
        }

        System.out.println("\nAvailable options for " + newTicket.getPassengerClass() + " passengers: ");

        for (String option : options) {
            if (getYesOrNo("Add " + option + " for only $100?\nEnter Y or N: ")) {
                newTicket.addOption(option);
            }

        }
    }

    private boolean pickSeat(Ticket newTicket) {

        if (newTicket instanceof SteerageTicket || newTicket instanceof CoachTicket) {
            return true; // Those brokies don't need seats anyways
        }

        if (newTicket instanceof FirstTicket) {
            if (seatTaken("FIRST")) {
                System.out.println("Sorry, First is sold out.");
                return false;
            }

            newTicket.setSeatCode("FIRST");
            return true;
        }

        if (newTicket instanceof CaptainTicket) {
            if (seatTaken("CAPTAIN")) {
                System.out.println("Sorry, Captain is sold out.");
                return false;
            }

            newTicket.setSeatCode("CAPTAIN");
            return true;
        }

        if (newTicket instanceof BusinessTicket && !businessSeatAvailable()) {
            System.out.println("Sorry, Business is sold out.");
            return false;
        }

        if(newTicket instanceof PremiumTicket && !premiumSeatAvailable()) {
            System.out.println("Sorry, Premium is sold out.");
            return false;
        }

        System.out.println("\nSelect an available " + newTicket.getPassengerClass() + " seat: ");
        showSeatMap();

        while (true) {
            System.out.print("Enter seat code: ");
            String chosenSeat = scnr.nextLine().strip().toUpperCase();

            if (newTicket instanceof BusinessTicket && !isBusinessSeat(chosenSeat)) {
                System.out.println("Business passengers may only choose middle seats B or E.");
            } else if (newTicket instanceof PremiumTicket && !isPremiumSeat(chosenSeat)) {
                System.out.println("Premium passengers may only choose seats A, C, D or F.");
            } else if (seatTaken(chosenSeat)) {
                System.out.println("The seat you selected is taken. If you require assistance reading, please ask an associate for assistance.");
            } else {
                newTicket.setSeatCode(chosenSeat);

                if (chosenSeat.equals("A5") || chosenSeat.equals("F5")) {
                    System.out.println("DISCLAIMER: By sitting in this seat, you hereby agree to maintain good vibes. The passenger assumes liability in the event of a door plug blowing out. In such an event, it is the responsibility of the passenger, due to poor vibes.");
                }

                return true;
            }
        }
    }

    private boolean isBusinessSeat(String seatCode) {
        return seatCode.matches("[BE][1-7]"); // Uses the .matches method built into the String class. Returns a boolean: true if the seat code matches the format of starting with B or E, and ending in 1 through 7.
    }

    private boolean isPremiumSeat(String seatCode) {
        return seatCode.matches("[ACDF][1-7]"); // Using the .matches method, return true if the seat code starts in A, C, D or F and ends in 1 thorugh 7
    }

    /**
     * The getYesOrNo method gets simple yes or no input from the user
     *
     * @param <prompt> <The question to ask the user>
     * @return <Returns true for yes, and false for no>
     */
    private boolean getYesOrNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String userInput = scnr.nextLine().strip().toLowerCase();

            if (userInput.equals("y")) {
                return true;
            } else if (userInput.equals("n")) {
                return false;
            } else {
                System.out.println("Please enter Y or N.");
            }
        }
    }

    private void showSeatMap() {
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
        System.out.println();
        System.out.println(captainSeat + " | " + seatFormat("C1") + " " + seatFormat("C2") + " " + seatFormat("C3") + " " + seatFormat("C4") + " " + seatFormat("C5") + " " + seatFormat("C6") + " " + seatFormat("C7"));
        System.out.println("\\ | " + seatFormat("B1") + " " + seatFormat("B2") + " " + seatFormat("B3") + " " + seatFormat("B4") + " " + seatFormat("B5") + " " + seatFormat("B6") + " " + seatFormat("B7"));
        System.out.println("\\ | " + seatFormat("A1") + " " + seatFormat("A2") + " " + seatFormat("A3") + " " + seatFormat("A4") + " " + seatFormat("A5") + " " + seatFormat("A6") + " " + seatFormat("A7"));
        System.out.println("  -----------------------**-----------");

    }

    /**
     * The seatFormat method formats seat codes to be displayed in the seat map
     *
     * @param <seatCode> <The seat to display>
     * @return <Returns the formatted string for use on the map>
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
     * @param <seatCode> <The seat to check>
     * @return <Returns true if the seat is taken, and false if not>
     */
    private boolean seatTaken(String seatCode) {
        for (Ticket ticket : ticketsBooked) {
            if (seatCode.equals(ticket.getSeatCode())) {
                return true;
            }
        }
        // If the end of the ticketsBooked ArrayList is reached without returning, then the seat is open
        return false;
    }

    private boolean businessSeatAvailable() {
        for (char row : new char[] {'B', 'E'}) {
            for (int number = 1; number <= 7; number++) {
                if(!seatTaken("" + row + number)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean premiumSeatAvailable() {
        for (char row : new char[] {'A', 'C', 'D', 'F'}) {
            for (int number = 1; number <= 7; number++) {
                if(!seatTaken("" + row + number)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void printReceipt(Ticket newTicket) {
    System.out.println("\nTicket Summary");
    System.out.println("Class: " + newTicket.getPassengerClass());
    System.out.println("Class price: $" + newTicket.getClassPrice());

    System.out.println("\nSelected options:");
    if (newTicket.getSelectedOptions().isEmpty()) {
        System.out.println("None");
    } else {
        for (String option : newTicket.getSelectedOptions()) {
            System.out.println(option + ": $100");
        }
    }

    if (newTicket.getSeatCode() != null) {
        System.out.println("\nSeat: " + newTicket.getSeatCode());
    }

    System.out.println("\nMandatory fees:");
    System.out.println("Boarding plane fee: $500");
    System.out.println("Oxygen fee: $1000");
    System.out.println("Value added tax: $1500");

    System.out.println("\nTOTAL: $" + newTicket.calculateTotalPrice());
}


    

}
