package Model;

public abstract class Property {
    private String id;
    private String address;
    private String city;
    private Zone zone;
    private Client owner;
    private double area;
    private int bedrooms;
    private ListingPurpose listingPurpose;
    private PropertyStatus status;
    private double price;

    public Property(String id, String address, String city, Zone zone, Client owner,
                    double area, int bedrooms, ListingPurpose listingPurpose, double price) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Property id cannot be empty.");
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
        if (owner == null) {
            throw new IllegalArgumentException("Owner cannot be empty.");
        }
        if (listingPurpose == null) {
            throw new IllegalArgumentException("Listing purpose cannot be empty.");
        }
        checkDetails(area, bedrooms, price);

        this.id = id.trim();
        this.address = address.trim();
        this.city = city.trim();
        this.zone = zone;
        this.owner = owner;
        this.area = area;
        this.bedrooms = bedrooms;
        this.listingPurpose = listingPurpose;
        this.price = price;
        this.status = PropertyStatus.AVAILABLE;
    }

    public void updateDetails(double area, int bedrooms, double price) {
        checkDetails(area, bedrooms, price);
        this.area = area;
        this.bedrooms = bedrooms;
        this.price = price;
    }

    private static void checkDetails(double area, int bedrooms, double price) {
        if (!Double.isFinite(area) || area <= 0) {
            throw new IllegalArgumentException("Area must be greater than zero.");
        }
        if (bedrooms < 0) {
            throw new IllegalArgumentException("Bedrooms cannot be negative.");
        }
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
    }

    public abstract String getKind();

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

    public Client getOwner() {
        return owner;
    }

    public void setOwner(Client owner) {
        if (owner == null) {
            throw new IllegalArgumentException("Owner cannot be empty.");
        }
        this.owner = owner;
    }

    public double getArea() {
        return area;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public ListingPurpose getListingPurpose() {
        return listingPurpose;
    }

    public PropertyStatus getStatus() {
        return status;
    }

    public void setStatus(PropertyStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be empty.");
        }
        this.status = status;
    }

    public double getPrice() {
        return price;
    }
}
