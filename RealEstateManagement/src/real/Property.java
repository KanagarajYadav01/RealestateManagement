
package real;

import java.util.ArrayList;

public class Property {

    int id, bhk;
    double price;

    String propertyName;
    String city;
    String status;
    String ownedBy;
    String bookedBy = "";

    ArrayList<String> favorites = new ArrayList<>();

    public Property(int id, String propertyName, String city,
                    int bhk, double price, String ownedBy) {

        this.id = id;
        this.propertyName = propertyName;
        this.city = city;
        this.bhk = bhk;
        this.price = price;
        this.ownedBy = ownedBy;
        this.status = "AVAILABLE";
    }
}
