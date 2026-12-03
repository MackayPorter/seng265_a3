package Model;

import java.util.ArrayList;

public class Building {
    private String id;
    private String address;
    private String city;
    private Zone zone;
    private ArrayList<Apartment> apartments;

    public Building(String id, String address, String city, Zone zone) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Building id cannot be empty.");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("City cannot be empty.");
        }
        if (zone == null) {
            throw new IllegalArgumentException("Zone cannot be empty.");
        }
        this.id = id.trim();
        this.address = address.trim();
        this.city = city.trim();
        this.zone = zone;
        this.apartments = new ArrayList<Apartment>();
    }

    public Apartment addApartment(String id, String unitNumber, int floor, Zone zone, Client owner,
                                  double area, int bedrooms, ListingPurpose listingPurpose, double price) {
        if (unitExists(unitNumber)) {
            throw new IllegalArgumentException("That unit already exists in this building.");
        }
        Apartment apartment = new Apartment(id, unitNumber, floor, address, city, this, zone, owner,
                area, bedrooms, listingPurpose, price);
        apartments.add(apartment);
        return apartment;
    }

    public void removeApartment(Apartment apartment) {
        apartments.remove(apartment);
    }

    private boolean unitExists(String unitNumber) {
        if (unitNumber == null) {
            return false;
        }
        String wanted = unitNumber.trim();
        for (int i = 0; i < apartments.size(); i++) {
            if (apartments.get(i).getUnitNumber().equalsIgnoreCase(wanted)) {
                return true;
            }
        }
        return false;
    }

    public String getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    public Zone getZone() {
        return zone;
    }

    public ArrayList<Apartment> getApartments() {
        return apartments;
    }
}
