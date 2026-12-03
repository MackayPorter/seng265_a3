package Model;

public class Apartment extends Property {
    private String unitNumber;
    private int floor;
    private Building building;

    public Apartment(String id, String unitNumber, int floor, String address, String city,
            Building building, Zone zone, Client owner, double area, int bedrooms,
            ListingPurpose listingPurpose, double price) {
        super(id, address, city, zone, owner, area, bedrooms, listingPurpose, price);
        if (unitNumber == null || unitNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Unit number cannot be empty.");
        }
        if (floor < 0) {
            throw new IllegalArgumentException("Floor cannot be negative.");
        }
        if (building == null) {
            throw new IllegalArgumentException("Building cannot be empty.");
        }
        this.unitNumber = unitNumber.trim();
        this.floor = floor;
        this.building = building;
    }

    public String getKind() {
        return "Apartment";
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public int getFloor() {
        return floor;
    }

    public Building getBuilding() {
        return building;
    }
}
