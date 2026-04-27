
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * The BookingSystem class handles most of the ticketing workflow.
 * 
 * It displays the menu, collects passenger choices, creates the
 * correct ticket type, handles paid options, assigns seats when required,
 * stores purchased tickets, and prints the final receipt.
 * 
 * April 23rd, 2026
 */

public class BookingSystem {

    private final Scanner scnr = new Scanner(System.in);
    private ArrayList<Ticket> ticketsBooked = new ArrayList<>();
    private SeatMap seatMap = new SeatMap(ticketsBooked);
    private int steerageBookings = 0;
    private int coachBookings = 0;
    private final int STEERAGE_CAPACITY = 493;
    private final int COACH_CAPACITY = 200;
    private final int HEADER_WIDTH = 40;
    private boolean running = true;

    public void run() {

        do {
            clrScreen();
            printHeader();
            mainMenu();

            if (running) {
                pause();
            }

        } while (running);

    }

    public void clrScreen() {
        System.out.print("\033[2J\033[1;1H");
    }

    private void printHeader() {
        System.out.println("========================================");
        System.out.println("         POLTERGEIST AIRWAYS");
        printDateAndTime();
        System.out.println("========================================");
        System.out.println();
    }

    public void printDateAndTime() {
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");
        String dateAndTime = today.format(dateFormatter) + " - " + now.format(timeFormatter);
        int leftPadding = (HEADER_WIDTH - dateAndTime.length()) / 2;
        System.out.println(" ".repeat(leftPadding) + dateAndTime);
    }

    public void mainMenu() {
        System.out.println("MAIN MENU");
        System.out.println("1. Book a flight");
        System.out.println("2. Check flight status");
        System.out.println("3. Exit" + "\n");
        int choice = getMenuChoice();

        switch (choice) {
            case 1:
                addNewTicket();
                break;
            case 2:
                clrScreen();
                printHeader();
                seatMap.showSeatMap(steerageBookings, coachBookings, STEERAGE_CAPACITY, COACH_CAPACITY);
                break;
            case 3:
                clrScreen();
                printHeader();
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
            System.out.print("Enter choice: ");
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
        printHeader();
        System.out.println("BOOK A FLIGHT");
        System.out.println();
        pickFlight();

        clrScreen();
        printHeader();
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

        if (soldOutBeforeOptions(newTicket)) {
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
        System.out.print("Enter a destination to search your options: ");
        scnr.nextLine();// At Poltergeist Airways, we don't believe passengers like choice. That's why we only offer one flight, which is given no matter what is entered here.
        System.out.println("\nSEARCH RESULTS:\n");
        System.out.println("1. Poltergeist Airways Flight 1282\n");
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
            System.out.println("Please choose your travel class:\n");
            System.out.println("1. Steerage");
            System.out.println("2. Coach");
            System.out.println("3. Business");
            System.out.println("4. Premium");
            System.out.println("5. First");
            System.out.println("6. Captain");
            System.out.print("\nEnter choice: ");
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
            if (seatMap.seatTaken("FIRST")) {
                System.out.println("Sorry, First is sold out.");
                return false;
            }

            System.out.println("\nCurrent seat map:");
            seatMap.showSeatMap(steerageBookings, coachBookings, STEERAGE_CAPACITY, COACH_CAPACITY);
            newTicket.setSeatCode("FIRST");
            return true;
        }

        if (newTicket instanceof CaptainTicket) {
            if (seatMap.seatTaken("CAPTAIN")) {
                System.out.println("Sorry, Captain is sold out.");
                return false;
            }

            System.out.println("\nCurrent seat map:");
            seatMap.showSeatMap(steerageBookings, coachBookings, STEERAGE_CAPACITY, COACH_CAPACITY);
            newTicket.setSeatCode("CAPTAIN");
            return true;
        }

        if (newTicket instanceof BusinessTicket && !seatMap.businessSeatAvailable()) {
            System.out.println("Sorry, Business is sold out.");
            return false;
        }

        if (newTicket instanceof PremiumTicket && !seatMap.premiumSeatAvailable()) {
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
            } else if (newTicket instanceof PremiumTicket && !seatMap.isPremiumSeat(chosenSeat)) {
                System.out.println("Premium passengers may only choose seats A, C, D, F, or a middle seat B or E for an additional fee.");
            } else if (seatMap.seatTaken(chosenSeat)) {
                System.out.println("The seat you selected is taken. If you require assistance reading, please ask an associate for assistance.");
            } else {
                if (newTicket instanceof PremiumTicket && seatMap.isMiddleSeat(chosenSeat)
                        && !newTicket.getSelectedOptions().contains("Middle Seat")) {
                    if (getYesOrNo("Middle seats are available for an additional $100. Add Middle Seat option?\nEnter Y or N: ")) {
                        newTicket.addOption("Middle Seat");
                    } else {
                        System.out.println("Please choose an aisle or window seat.");
                        continue;
                    }
                }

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
     * The soldOutBeforeOptions method catches cabins that are already fully sold out
     * before asking a passenger about paid options.
     *
     * @param newTicket the ticket class being purchased
     * @return true if no ticket of this class can be sold
     */
    private boolean soldOutBeforeOptions(Ticket newTicket) {
        if (newTicket instanceof FirstTicket && seatMap.seatTaken("FIRST")) {
            System.out.println("Sorry, First is sold out.");
            return true;
        } else if (newTicket instanceof CaptainTicket && seatMap.seatTaken("CAPTAIN")) {
            System.out.println("Sorry, Captain is sold out.");
            return true;
        } else if (newTicket instanceof BusinessTicket && !seatMap.businessSeatAvailable()) {
            System.out.println("Sorry, Business is sold out.");
            return true;
        } else if (newTicket instanceof PremiumTicket && !seatMap.anyPremiumSeatAvailable()) {
            System.out.println("Sorry, Premium is sold out.");
            return true;
        }

        return false;
    }

    private void printReceipt(Ticket newTicket) {
        System.out.println("\n----------- Ticket Summary -----------");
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

        System.out.println("--------------------------------------");
        System.out.println("TOTAL: $" + newTicket.calculateTotalPrice());
    }
}
