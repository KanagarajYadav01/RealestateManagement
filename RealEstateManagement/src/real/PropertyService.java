
package real;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class PropertyService {

    ArrayList<Property> props = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();
    ArrayList<Favorite> favorites = new ArrayList<>();

    Scanner sc;
    int idCounter = 1;

    NumberFormat rupeeFormat =
        NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

    public PropertyService(Scanner sc) {
        this.sc = sc;
    }

    // Find or create user
    private User getUser(String name) {
        for (User u : users) {
            if (u.name.equalsIgnoreCase(name)) {
                return u;
            }
        }

        User user = new User(name);
        users.add(user);
        return user;
    }

    // Find property using ID
    private Property findProperty(int id) {
        for (Property p : props) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }

    // Add property
    public void addProperty() {

        System.out.print("Enter Property Name: ");
        String name = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        System.out.print("Enter BHK: ");
        int bhk = sc.nextInt();

        System.out.print("Enter Selling Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Owner Name: ");
        String owner = sc.nextLine();

        Property p = new Property(
            idCounter++, name, city, bhk, price, owner
        );

        props.add(p);

        System.out.println("Property Added Successfully!");
    }

    // Print property
    public void printProperty(Property p) {

        System.out.println("\n------------------------------");
        System.out.println("Property ID   : " + p.id);
        System.out.println("Property Name : " + p.propertyName);
        System.out.println("City          : " + p.city);
        System.out.println("BHK           : " + p.bhk);
        System.out.println("Price         : " + rupeeFormat.format(p.price));
        System.out.println("Status        : " + p.status);
        System.out.println("Owned By      : " + p.ownedBy);

        if (!p.bookedBy.isEmpty()) {
            System.out.println("Booked By     : " + p.bookedBy);
        }

        System.out.println("------------------------------");
    }

    // View properties
    public void viewProperties(boolean onlyAvailable) {

        if (props.isEmpty()) {
            System.out.println("No Properties Available!");
            return;
        }

        boolean found = false;

        for (Property p : props) {

            if (onlyAvailable && !p.status.equals("AVAILABLE")) {
                continue;
            }

            printProperty(p);
            found = true;
        }

        if (!found) {
            System.out.println("No Available Properties!");
        }
    }

    // Search by city
    public void searchProperty() {

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        boolean found = false;

        for (Property p : props) {
            if (p.city.equalsIgnoreCase(city)
                    && p.status.equals("AVAILABLE")) {

                printProperty(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Properties Found!");
        }
    }

    // Search by budget
    public void searchByBudget() {

        System.out.print("Enter Minimum Budget: ");
        double min = sc.nextDouble();

        System.out.print("Enter Maximum Budget: ");
        double max = sc.nextDouble();
        sc.nextLine();

        boolean found = false;

        for (Property p : props) {
            if (p.price >= min && p.price <= max
                    && p.status.equals("AVAILABLE")) {

                printProperty(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Properties Found in This Budget!");
        }
    }

    // Search by BHK
    public void searchByBHK() {

        System.out.print("Enter BHK: ");
        int bhk = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Property p : props) {
            if (p.bhk == bhk && p.status.equals("AVAILABLE")) {
                printProperty(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Properties Found!");
        }
    }

    // Book property
    public void bookProperty() {

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Property ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Property p = findProperty(id);

        if (p == null) {
            System.out.println("Property ID Not Found!");
            return;
        }

        if (!p.status.equals("AVAILABLE")) {
            System.out.println("Property is not available!");
            return;
        }

        if (!p.bookedBy.isEmpty()) {
            System.out.println("Property Already Booked!");
            return;
        }

        getUser(name);

        p.bookedBy = name;
        bookings.add(new Booking(id, name));

        System.out.println("Property Booked Successfully!");
    }

    // View bookings
    public void viewBookings() {

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Booking b : bookings) {
            if (b.buyerName.equalsIgnoreCase(name)) {

                Property p = findProperty(b.propertyId);

                if (p != null && p.bookedBy.equalsIgnoreCase(name)) {
                    printProperty(p);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No Bookings Found!");
        }
    }

    // Add to favorites
    public void addFavorite() {

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Property ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Property p = findProperty(id);

        if (p == null) {
            System.out.println("Property ID Not Found!");
            return;
        }

        if (!p.status.equals("AVAILABLE")) {
            System.out.println("Property is not available!");
            return;
        }

        for (Favorite f : favorites) {
            if (f.propertyId == id
                    && f.userName.equalsIgnoreCase(name)) {

                System.out.println("Already Added to Favorites!");
                return;
            }
        }

        getUser(name);
        favorites.add(new Favorite(id, name));
        p.favorites.add(name);

        System.out.println("Added to Favorites Successfully!");
    }

    // View favorites
    public void viewFavorites() {

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Favorite f : favorites) {
            if (f.userName.equalsIgnoreCase(name)) {

                Property p = findProperty(f.propertyId);

                if (p != null && p.status.equals("AVAILABLE")) {
                    printProperty(p);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No Favorite Properties Found!");
        }
    }

    // Sort by price
    public void sortByPrice() {

        ArrayList<Property> available = new ArrayList<>();

        for (Property p : props) {
            if (p.status.equals("AVAILABLE")) {
                available.add(p);
            }
        }

        Collections.sort(available,
            Comparator.comparingDouble(p -> p.price));

        if (available.isEmpty()) {
            System.out.println("No Available Properties!");
            return;
        }

        System.out.println("\nProperties Sorted by Lowest Price:");

        for (Property p : available) {
            printProperty(p);
        }
    }

    // Buy property
    public void buyProperty() {

        System.out.print("Enter Property ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Property p = findProperty(id);

        if (p == null) {
            System.out.println("Property ID Not Found!");
            return;
        }

        if (!p.status.equals("AVAILABLE")) {
            System.out.println("Property Already Sold!");
            return;
        }

        System.out.print("Enter Your Name: ");
        String buyerName = sc.nextLine();

        if (!p.bookedBy.isEmpty()
                && !p.bookedBy.equalsIgnoreCase(buyerName)) {

            System.out.println("Property is booked by another buyer!");
            return;
        }

        getUser(buyerName);

        p.ownedBy = buyerName;
        p.status = "SOLD";
        p.bookedBy = "";

        bookings.removeIf(b ->
            b.propertyId == id
        );

        System.out.println("\nCongratulations " + buyerName + "!");
        System.out.println("You purchased: " + p.propertyName);
        System.out.println("Price: " + rupeeFormat.format(p.price));
    }

    // Update property
    public void updateProperty() {

        System.out.print("Enter Property ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Property p = findProperty(id);

        if (p == null) {
            System.out.println("Property Not Found!");
            return;
        }

        System.out.print("Enter New Status (AVAILABLE / SOLD): ");
        String status = sc.nextLine().toUpperCase();

        if (!status.equals("AVAILABLE") && !status.equals("SOLD")) {
            System.out.println("Invalid Status!");
            return;
        }

        p.status = status;

        System.out.print("Enter Owner Name: ");
        p.ownedBy = sc.nextLine();

        if (status.equals("SOLD")) {
            p.bookedBy = "";
            bookings.removeIf(b -> b.propertyId == id);
        }

        System.out.println("Property Updated Successfully!");
    }

    // Property statistics
    public void propertyStatistics() {

        int total = props.size();
        int available = 0;
        int sold = 0;
        int booked = 0;

        double totalValue = 0;
        double soldValue = 0;

        for (Property p : props) {

            totalValue += p.price;

            if (p.status.equals("AVAILABLE")) {
                available++;
            }

            if (p.status.equals("SOLD")) {
                sold++;
                soldValue += p.price;
            }

            if (!p.bookedBy.isEmpty()) {
                booked++;
            }
        }

        System.out.println("\n====== PROPERTY STATISTICS ======");
        System.out.println("Total Properties     : " + total);
        System.out.println("Available Properties : " + available);
        System.out.println("Sold Properties      : " + sold);
        System.out.println("Booked Properties    : " + booked);
        System.out.println("Total Property Value : " + rupeeFormat.format(totalValue));
        System.out.println("Total Sold Value     : " + rupeeFormat.format(soldValue));
    }
}
