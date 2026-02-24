import java.util.Scanner;

public class LibraryManagementApp {
    static Scanner scanner = new Scanner(System.in);

    static void main() {

        while (true) {
            System.out.println("Welcome to Library Management application");

            System.out.println("-------------------------------");
            System.out.println("List of function of application");
            System.out.println("-------------------------------");
            System.out.println("1. Calculate the book return penalty fee");
            System.out.println("2. Register for a VIP library card");
            System.out.println("3. Statistics on the number of books received into the warehouse");
            System.out.println("-------------------------------");
            System.out.print("-> Please enter the function or press 0 to exit: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1:
                    calculateReturnBooksPenaltyFee();
                    System.out.println();
                    break;
                case 2:
                    System.out.println("Function 2 is updating...\n");
                    break;
                case 3:
                    System.out.println("Function 3 is updating...\n");
                    break;
            }
        }

    }

    static void calculateReturnBooksPenaltyFee() {
        float sumOfPenaltyFee = 0;

        System.out.print("Please enter number of books have to return: ");
        int numOfReturnBooks = scanner.nextInt();

        for (int i = 0; i < numOfReturnBooks; i++) {
            System.out.print("Please enter number of expiration days of book[" + (i + 1) + "]: ");
            int numOfExpirationDays = scanner.nextInt();
            float returnBooksPenaltyFee = 0;

            if (numOfExpirationDays >= 1 && numOfExpirationDays <= 5) {
                returnBooksPenaltyFee = 2000 * numOfExpirationDays;
            } else if (numOfExpirationDays > 5) {
                int numOfDaysLateAfter5Days = numOfExpirationDays - 5;
                returnBooksPenaltyFee = (2000 * 5) + (5000 * numOfDaysLateAfter5Days);
            }
            sumOfPenaltyFee += returnBooksPenaltyFee;
        }

        System.out.println("Total of return books penalty fee is: " + sumOfPenaltyFee);
    }
}
