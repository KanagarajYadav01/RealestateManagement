
package real;

import java.util.Scanner;

public class PropertyManagement {

    static Scanner sc = new Scanner(System.in);

    static PropertyService service = new PropertyService(sc);

    public static void main(String[] args) {

        int roleChoice;

        do {
            System.out.println("\n===== REAL ESTATE MANAGEMENT SYSTEM =====");
            System.out.println("1. Dealer Portal");
            System.out.println("2. User (Buyer) Portal");
            System.out.println("0. Exit");

            System.out.print("Select Role: ");
            roleChoice = sc.nextInt();
            sc.nextLine();

            switch (roleChoice) {

                case 1:
                    dealerMenu();
                    break;

                case 2:
                    userMenu();
                    break;

                case 0:
                    System.out.println("Thank you for using Real Estate System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (roleChoice != 0);
    }

    // Dealer menu
    static void dealerMenu() {

        int choice;

        do {
            System.out.println("\n========== DEALER MENU ==========");
            System.out.println("1. List New Property");
            System.out.println("2. View All Properties");
            System.out.println("3. Update Property Status / Owner");
            System.out.println("4. Property Statistics");
            System.out.println("0. Back to Main Menu");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    service.addProperty();
                    break;

                case 2:
                    service.viewProperties(false);
                    break;

                case 3:
                    service.updateProperty();
                    break;

                case 4:
                    service.propertyStatistics();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);
    }

    // User menu
    static void userMenu() {

        int choice;

        do {
            System.out.println("\n========== USER MENU ==========");
            System.out.println("1. View Available Properties");
            System.out.println("2. Search Property by City");
            System.out.println("3. Search Property by Budget");
            System.out.println("4. Search Property by BHK");
            System.out.println("5. Buy Property");
            System.out.println("6. Book Property");
            System.out.println("7. View My Bookings");
            System.out.println("8. Add to Favorites");
            System.out.println("9. View Favorites");
            System.out.println("10. Sort Properties by Price");
            System.out.println("0. Back to Main Menu");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    service.viewProperties(true);
                    break;

                case 2:
                    service.searchProperty();
                    break;

                case 3:
                    service.searchByBudget();
                    break;

                case 4:
                    service.searchByBHK();
                    break;

                case 5:
                    service.buyProperty();
                    break;

                case 6:
                    service.bookProperty();
                    break;

                case 7:
                    service.viewBookings();
                    break;

                case 8:
                    service.addFavorite();
                    break;

                case 9:
                    service.viewFavorites();
                    break;

                case 10:
                    service.sortByPrice();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);
    }
}
