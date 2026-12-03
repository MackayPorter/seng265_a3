package Model;

public class House extends Property {
    public House(String id, String address, String city, Zone zone, Client owner,
                 double area, int bedrooms, ListingPurpose listingPurpose, double price) {
        super(id, address, city, zone, owner, area, bedrooms, listingPurpose, price);
    }

    public String getKind() {
        return "House";
    }
}
