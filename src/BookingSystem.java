
import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class BookingSystem {

    private final Scanner scnr = new Scanner(System.in);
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
                System.out.println("Chose 1");
                addNewTicket();
                break;
            case 2:
                System.out.println("Chose 2");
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
        System.out.println("Choose a destination: ");

    }

    private void showSeatMap() {
        System.out.println("Seat map soon.");
    }

    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scnr.nextLine();
    }

    public int getClassChoice() {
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
}
