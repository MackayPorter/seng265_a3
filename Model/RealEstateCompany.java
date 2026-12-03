package Model;

import java.time.LocalDate;
import java.util.ArrayList;

public class RealEstateCompany {
    private String name;
    private ArrayList<Client> clients;
    private ArrayList<Zone> zones;
    private ArrayList<Building> buildings;
    private ArrayList<House> houses;
    private ArrayList<RentalAgreement> rentals;
    private ArrayList<SaleAgreement> sales;

    public RealEstateCompany(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name cannot be empty.");
        }
        this.name = name.trim();
        this.clients = new ArrayList<Client>();
        this.zones = new ArrayList<Zone>();
        this.buildings = new ArrayList<Building>();
        this.houses = new ArrayList<House>();
        this.rentals = new ArrayList<RentalAgreement>();
        this.sales = new ArrayList<SaleAgreement>();
    }

    public void registerClient(String id, ClientRole role, String name, String email, String phone, String address) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Client id cannot be empty.");
        }
        if (findClient(id) != null) {
            throw new IllegalArgumentException("A client with that id already exists.");
        }
        Client client = new Client(id, role, name, email, phone, address);
        clients.add(client);
    }

    public void registerZone(String id, String name, boolean hasRates, double rentPerSquareMetre, double managementRate) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Zone id cannot be empty.");
        }
        if (findZone(id) != null) {
            throw new IllegalArgumentException("A zone with that id already exists.");
        }
        Zone zone = new Zone(id, name, hasRates, rentPerSquareMetre, managementRate);
        zones.add(zone);
    }

    public void registerBuilding(String id, String address, String city, String zoneId) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Building id cannot be empty.");
        }
        if (findBuilding(id) != null) {
            throw new IllegalArgumentException("A building with that id already exists.");
        }
        Zone zone = requireZone(zoneId);
        Building building = new Building(id, address, city, zone);
        buildings.add(building);
    }

    public void registerHouse(String id, String address, String city, String zoneId, String ownerId,
                              double area, int bedrooms, ListingPurpose listingPurpose, double price) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Property id cannot be empty.");
        }
        if (findProperty(id) != null) {
            throw new IllegalArgumentException("A property with that id already exists.");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }
        if (houseAddressExists(address)) {
            throw new IllegalArgumentException("A house with that address already exists.");
        }
        Zone zone = requireZone(zoneId);
        Client owner = requireOwner(ownerId);
        House house = new House(id, address, city, zone, owner, area, bedrooms, listingPurpose, price);
        houses.add(house);
    }

    public void registerApartment(String buildingId, String id, String unitNumber, int floor, String zoneId,
                                  String ownerId, double area, int bedrooms, ListingPurpose listingPurpose, double price) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Property id cannot be empty.");
        }
        Building building = findBuilding(buildingId);
        if (building == null) {
            throw new IllegalArgumentException("No building with that id.");
        }
        if (findProperty(id) != null) {
            throw new IllegalArgumentException("A property with that id already exists.");
        }
        Zone zone = requireZone(zoneId);
        Client owner = requireOwner(ownerId);
        building.addApartment(id, unitNumber, floor, zone, owner, area, bedrooms, listingPurpose, price);
    }

    public RentalAgreement rentProperty(String propertyId, String tenantId, LocalDate startDate, LocalDate endDate, double rentAmount) {
        Property property = requireProperty(propertyId);
        Client tenant = requireTenant(tenantId);
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date are required.");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date is before the start date.");
        }
        if (property.getStatus() == PropertyStatus.RENTED) {
            throw new IllegalStateException("Property is already rented.");
        }
        if (property.getStatus() != PropertyStatus.AVAILABLE) {
            throw new IllegalStateException("Property is not available.");
        }
        if (property.getListingPurpose() == ListingPurpose.SALE) {
            throw new IllegalStateException("This property is not offered for rent.");
        }
        if (!Double.isFinite(rentAmount) || rentAmount <= 0) {
            throw new IllegalArgumentException("Rent must be greater than zero.");
        }
        if (!property.getZone().hasRates()) {
            throw new IllegalArgumentException("Zone has no rate data.");
        }

        RentalAgreement agreement = new RentalAgreement(property, tenant, startDate, endDate, rentAmount);
        property.setStatus(PropertyStatus.RENTED);
        rentals.add(agreement);
        return agreement;
    }

    public SaleAgreement sellProperty(String propertyId, String sellerId, String buyerId, double salePrice, LocalDate saleDate) {
        Property property = requireProperty(propertyId);
        Client seller = findClient(sellerId);
        if (seller == null) {
            throw new IllegalArgumentException("Seller is not registered.");
        }
        if (property.getOwner() != seller) {
            throw new IllegalArgumentException("Seller is not the owner of this property.");
        }
        Client buyer = findClient(buyerId);
        if (buyer == null) {
            throw new IllegalArgumentException("Buyer is not registered.");
        }
        if (buyer.getRole() != ClientRole.OWNER) {
            throw new IllegalArgumentException("Buyer is not a registered owner.");
        }
        if (buyer == seller) {
            throw new IllegalArgumentException("Buyer is already the owner.");
        }
        if (property.getStatus() == PropertyStatus.RENTED) {
            throw new IllegalStateException("Property is rented and cannot be sold.");
        }
        if (property.getStatus() == PropertyStatus.SOLD) {
            throw new IllegalStateException("Property is already sold.");
        }
        if (property.getStatus() != PropertyStatus.AVAILABLE) {
            throw new IllegalStateException("Property is not available.");
        }
        if (property.getListingPurpose() == ListingPurpose.RENT) {
            throw new IllegalStateException("This property is not offered for sale.");
        }
        if (saleDate == null) {
            throw new IllegalArgumentException("Sale date is required.");
        }
        if (!Double.isFinite(salePrice) || salePrice <= 0) {
            throw new IllegalArgumentException("Sale price must be greater than zero.");
        }

        SaleAgreement agreement = new SaleAgreement(property, seller, buyer, salePrice, saleDate);
        property.setOwner(buyer);
        property.setStatus(PropertyStatus.SOLD);
        sales.add(agreement);
        return agreement;
    }

    public ArrayList<Property> searchProperties(String zoneId, int bedrooms, boolean useMinPrice, double minPrice,
                                                boolean useMaxPrice, double maxPrice, PropertyStatus status) {
        int filterCount = 0;
        if (zoneId != null && !zoneId.trim().isEmpty()) {
            filterCount = filterCount + 1;
        }
        if (bedrooms >= 0) {
            filterCount = filterCount + 1;
        }
        if (useMinPrice) {
            filterCount = filterCount + 1;
        }
        if (useMaxPrice) {
            filterCount = filterCount + 1;
        }
        if (status != null) {
            filterCount = filterCount + 1;
        }
        if (filterCount < 2) {
            throw new IllegalArgumentException("Enter at least two filters.");
        }
        if (useMinPrice && useMaxPrice && minPrice > maxPrice) {
            throw new IllegalArgumentException("Minimum price is greater than the maximum price.");
        }

        ArrayList<Property> matches = new ArrayList<Property>();
        ArrayList<Property> all = allProperties();
        for (int i = 0; i < all.size(); i++) {
            Property property = all.get(i);
            if (zoneId != null && !zoneId.trim().isEmpty()
                    && !property.getZone().getId().equalsIgnoreCase(zoneId.trim())) {
                continue;
            }
            if (bedrooms >= 0 && property.getBedrooms() != bedrooms) {
                continue;
            }
            if (useMinPrice && property.getPrice() < minPrice) {
                continue;
            }
            if (useMaxPrice && property.getPrice() > maxPrice) {
                continue;
            }
            if (status != null && property.getStatus() != status) {
                continue;
            }
            matches.add(property);
        }
        return matches;
    }

    public TransactionReport reportTransactions(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date are required.");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date is after the end date.");
        }

        ArrayList<RentalAgreement> rentalMatches = new ArrayList<RentalAgreement>();
        for (int i = 0; i < rentals.size(); i++) {
            RentalAgreement rental = rentals.get(i);
            if (!rental.getStartDate().isBefore(startDate) && !rental.getStartDate().isAfter(endDate)) {
                rentalMatches.add(rental);
            }
        }

        ArrayList<SaleAgreement> saleMatches = new ArrayList<SaleAgreement>();
        for (int i = 0; i < sales.size(); i++) {
            SaleAgreement sale = sales.get(i);
            if (!sale.getSaleDate().isBefore(startDate) && !sale.getSaleDate().isAfter(endDate)) {
                saleMatches.add(sale);
            }
        }
        return new TransactionReport(rentalMatches, saleMatches);
    }

    public RentEstimate estimateRent(String propertyId) {
        Property property = findProperty(propertyId);
        if (property == null) {
            throw new IllegalArgumentException("No property with that id.");
        }
        Zone zone = property.getZone();
        if (!zone.hasRates()) {
            throw new IllegalArgumentException("Zone has no rate data.");
        }
        double suggestedRent = property.getArea() * zone.getRentPerSquareMetre();
        double managementAmount = suggestedRent * zone.getManagementRate();
        double ownerAmount = suggestedRent - managementAmount;
        return new RentEstimate(suggestedRent, managementAmount, ownerAmount);
    }

    public void updateClient(String id, String name, String email, String phone, String address) {
        Client client = findClient(id);
        if (client == null) {
            throw new IllegalArgumentException("No client with that id.");
        }
        client.updateContact(name, email, phone, address);
    }

    public void deleteClient(String id) {
        Client client = findClient(id);
        if (client == null) {
            throw new IllegalArgumentException("No client with that id.");
        }

        ArrayList<Property> properties = allProperties();
        for (int i = 0; i < properties.size(); i++) {
            if (properties.get(i).getOwner() == client) {
                throw new IllegalStateException("Client owns a property and cannot be deleted.");
            }
        }
        for (int i = 0; i < rentals.size(); i++) {
            RentalAgreement rental = rentals.get(i);
            if (rental.getTenant() == client && rental.getStatus() == AgreementStatus.ACTIVE) {
                throw new IllegalStateException("Client has an active rental and cannot be deleted.");
            }
        }
        for (int i = 0; i < sales.size(); i++) {
            SaleAgreement sale = sales.get(i);
            if (sale.getSeller() == client || sale.getBuyer() == client) {
                throw new IllegalStateException("Client has an agreement and cannot be deleted.");
            }
        }
        clients.remove(client);
    }

    public void updateProperty(String id, double area, int bedrooms, double price) {
        Property property = findProperty(id);
        if (property == null) {
            throw new IllegalArgumentException("No property with that id.");
        }
        rejectIfRentedOrSold(property, "changed");
        property.updateDetails(area, bedrooms, price);
    }

    public void deleteProperty(String id) {
        Property property = findProperty(id);
        if (property == null) {
            throw new IllegalArgumentException("No property with that id.");
        }
        rejectIfRentedOrSold(property, "deleted");
        if (property instanceof House) {
            houses.remove(property);
        } else if (property instanceof Apartment) {
            Apartment apartment = (Apartment) property;
            apartment.getBuilding().removeApartment(apartment);
        }
    }

    public String getName() {
        return name;
    }

    public ArrayList<Client> getClients() {
        return clients;
    }

    public ArrayList<Zone> getZones() {
        return zones;
    }

    public ArrayList<Building> getBuildings() {
        return buildings;
    }

    public ArrayList<House> getHouses() {
        return houses;
    }

    public ArrayList<RentalAgreement> getRentals() {
        return rentals;
    }

    public ArrayList<SaleAgreement> getSales() {
        return sales;
    }

    public ArrayList<Property> getProperties() {
        return allProperties();
    }

    private void rejectIfRentedOrSold(Property property, String action) {
        if (property.getStatus() == PropertyStatus.RENTED) {
            throw new IllegalStateException("Property is rented and cannot be " + action + ".");
        }
        if (property.getStatus() == PropertyStatus.SOLD) {
            throw new IllegalStateException("Property is sold and cannot be " + action + ".");
        }
    }

    private Client requireOwner(String id) {
        Client client = findClient(id);
        if (client == null) {
            throw new IllegalArgumentException("Owner is not registered.");
        }
        if (client.getRole() != ClientRole.OWNER) {
            throw new IllegalArgumentException("That client is not an owner.");
        }
        return client;
    }

    private Client requireTenant(String id) {
        Client client = findClient(id);
        if (client == null) {
            throw new IllegalArgumentException("Tenant is not registered.");
        }
        if (client.getRole() != ClientRole.TENANT) {
            throw new IllegalArgumentException("That client is not a tenant.");
        }
        return client;
    }

    private Zone requireZone(String id) {
        Zone zone = findZone(id);
        if (zone == null) {
            throw new IllegalArgumentException("No zone with that id.");
        }
        return zone;
    }

    private Property requireProperty(String id) {
        Property property = findProperty(id);
        if (property == null) {
            throw new IllegalArgumentException("No property with that id.");
        }
        return property;
    }

    private Client findClient(String id) {
        if (id == null) {
            return null;
        }
        String wanted = id.trim();
        for (int i = 0; i < clients.size(); i++) {
            Client client = clients.get(i);
            if (client.getId().equalsIgnoreCase(wanted)) {
                return client;
            }
        }
        return null;
    }

    private Zone findZone(String id) {
        if (id == null) {
            return null;
        }
        String wanted = id.trim();
        for (int i = 0; i < zones.size(); i++) {
            Zone zone = zones.get(i);
            if (zone.getId().equalsIgnoreCase(wanted)) {
                return zone;
            }
        }
        return null;
    }

    private Building findBuilding(String id) {
        if (id == null) {
            return null;
        }
        String wanted = id.trim();
        for (int i = 0; i < buildings.size(); i++) {
            Building building = buildings.get(i);
            if (building.getId().equalsIgnoreCase(wanted)) {
                return building;
            }
        }
        return null;
    }

    private Property findProperty(String id) {
        if (id == null) {
            return null;
        }
        String wanted = id.trim();
        ArrayList<Property> all = allProperties();
        for (int i = 0; i < all.size(); i++) {
            Property property = all.get(i);
            if (property.getId().equalsIgnoreCase(wanted)) {
                return property;
            }
        }
        return null;
    }

    private boolean houseAddressExists(String address) {
        String wanted = address.trim().toLowerCase();
        for (int i = 0; i < houses.size(); i++) {
            if (houses.get(i).getAddress().trim().toLowerCase().equals(wanted)) {
                return true;
            }
        }
        return false;
    }

    private ArrayList<Property> allProperties() {
        ArrayList<Property> all = new ArrayList<Property>();
        for (int i = 0; i < houses.size(); i++) {
            all.add(houses.get(i));
        }
        for (int i = 0; i < buildings.size(); i++) {
            ArrayList<Apartment> apartments = buildings.get(i).getApartments();
            for (int j = 0; j < apartments.size(); j++) {
                all.add(apartments.get(j));
            }
        }
        return all;
    }
}
