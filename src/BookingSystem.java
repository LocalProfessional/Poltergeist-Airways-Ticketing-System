
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * The BookingSystem class controls the main ticketing workflow.
 * It handles the menu, passenger prompts, ticket creation, seat selection, and receipts.
 */
public class BookingSystem {

    private final Scanner scnr = new Scanner(System.in);
    private ArrayList<Ticket> ticketsBooked = new ArrayList<>();
    private SeatMap seatMap = new SeatMap(ticketsBooked);
    private int steerageBookings = 0;
    private int coachBookings = 0;
    private final int STEERAGE_CAPACITY = 493;
    private final int COACH_CAPACITY = 200;
    private final int BUSINESS_CAPACITY = 14;
    private final int PREMIUM_CAPACITY = 28;
    private final int FIRST_CAPACITY = 1;
    private final int CAPTAIN_CAPACITY = 1;
    private boolean running = true;

    /**
     * The BookingSystem constructor creates a new booking system.
     * The ticket list and seat map start empty when the program begins.
     */
    public BookingSystem() {
    }

    /**
     * The run method keeps the program running until the user chooses to exit.
     */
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

    /**
     * The clrScreen method clears the terminal screen.
     */
    public void clrScreen() {
        System.out.println("\033[2J\033[1;1H");
    }

    /**
     * The printTime method prints the current time.
     */
    public void printTime() {
        LocalTime now = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
        String theTime = now.format(formatter);
        System.out.println(theTime);
    }

    /**
     * The mainMenu method displays the main menu and sends the user to the selected option.
     */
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
                seatMap.showSeatMap(steerageBookings, coachBookings, STEERAGE_CAPACITY, COACH_CAPACITY);
                break;
            case 3:
                clrScreen();
                System.out.println("Thank you for flying Poltergeist Airways!");
                running = false;
                break;
        }
    }

    /**
     * The getMenuChoice method handles user input for mainMenu.
     *
     * @return the valid menu choice entered by the user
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

    /**
     * The addNewTicket method walks the user through buying a ticket.
     * It creates the correct ticket type, handles options, assigns seats when needed,
     * and stores the finished ticket.
     */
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

    /**
     * The pause method waits for the user to press Enter before continuing.
     */
    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scnr.nextLine();
    }

    /**
     * The pickFlight method asks the user to pick a flight.
     * Poltergeist Airways only has one flight, because passengers do not need choices.
     *
     * @return the selected flight number choice
     */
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

    /**
     * The getClassChoice method asks the user which passenger class they want.
     *
     * @return the valid passenger class choice entered by the user
     */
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

    /**
     * The pickOptions method asks the user about each available option for the ticket.
     *
     * @param newTicket the ticket currently being purchased
     */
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

    /**
     * The pickSeat method assigns a seat when the selected passenger class has seating.
     * It also makes sure the selected seat is allowed for the ticket class and not already taken.
     *
     * @param newTicket the ticket currently being purchased
     * @return true if the ticket can continue being booked, and false if the class is sold out
     */
    private boolean pickSeat(Ticket newTicket) {

        if (newTicket instanceof SteerageTicket || newTicket instanceof CoachTicket) {
            return true; // Those brokies don't need seats anyways
        }

        if (newTicket instanceof FirstTicket) {
            if (seatMap.seatTaken("FIRST")) {
                System.out.println("Sorry, First is sold out.");
                return false;
            }

            newTicket.setSeatCode("FIRST");
            return true;
        }

        if (newTicket instanceof CaptainTicket) {
            if (seatMap.seatTaken("CAPTAIN")) {
                System.out.println("Sorry, Captain is sold out.");
                return false;
            }

            newTicket.setSeatCode("CAPTAIN");
            return true;
        }

        if (newTicket instanceof BusinessTicket && !seatMap.businessSeatAvailable()) {
            System.out.println("Sorry, Business is sold out.");
            return false;
        }

        if(newTicket instanceof PremiumTicket && !seatMap.premiumSeatAvailable(newTicket)) {
            System.out.println("Sorry, Premium is sold out.");
            return false;
        }

        System.out.println("\nSelect an available " + newTicket.getPassengerClass() + " seat: ");
        seatMap.showSeatMap(steerageBookings, coachBookings, STEERAGE_CAPACITY, COACH_CAPACITY);

        while (true) {
            System.out.print("Enter seat code: ");
            String chosenSeat = scnr.nextLine().strip().toUpperCase();

            if (newTicket instanceof BusinessTicket && !seatMap.isBusinessSeat(chosenSeat)) {
                System.out.println("Business passengers may only choose middle seats B or E.");
            } else if (newTicket instanceof PremiumTicket && !seatMap.isPremiumSeat(chosenSeat, newTicket)) {
                System.out.println("Premium passengers may only choose seats A, C, D or F unless they selected the Middle Seat option.");
            } else if (seatMap.seatTaken(chosenSeat)) {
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

    /**
     * The getYesOrNo method gets simple yes or no input from the user
     *
     * @param prompt the question to ask the user
     * @return true for yes, and false for no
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

    /**
     * The printReceipt method prints the final ticket summary and total price.
     *
     * @param newTicket the ticket that was just purchased
     */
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
