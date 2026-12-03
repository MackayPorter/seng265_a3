package cli;

import java.time.LocalDate;
import java.util.ArrayList;
import Model.Apartment;
import Model.Client;
import Model.ClientRole;
import Model.ListingPurpose;
import Model.Property;
import Model.PropertyStatus;
import Model.RealEstateCompany;
import Model.RentEstimate;
import Model.RentalAgreement;
import Model.SaleAgreement;
import Model.TransactionReport;
import Model.Zone;

public class Main {
    private static InputHelper input;
    private static RealEstateCompany company;

    public static void main(String[] args) {
        input = new InputHelper();
        company = new RealEstateCompany("Mackay Real Estate");
        SampleData.load(company);
        runMenu();
        input.close();
    }

    private static void runMenu() {
        boolean running = true;
        while (running) {
            printMenu();
            int option = input.readInt("Select an option: ", 0, 16);
            try {
                if (option == 0) {
                    running = false;
                    System.out.println("Goodbye.");
                } else if (option == 1) {
                    registerClient(ClientRole.OWNER);
                } else if (option == 2) {
                    registerClient(ClientRole.TENANT);
                } else if (option == 3) {
                    registerZone();
                } else if (option == 4) {
                    registerBuilding();
                } else if (option == 5) {
                    registerHouse();
                } else if (option == 6) {
                    registerApartment();
                } else if (option == 7) {
                    rentProperty();
                } else if (option == 8) {
                    sellProperty();
                } else if (option == 9) {
                    searchProperties();
                } else if (option == 10) {
                    reportTransactions();
                } else if (option == 11) {
                    estimateRent();
                } else if (option == 12) {
                    updateClient();
                } else if (option == 13) {
                    deleteClient();
                } else if (option == 14) {
                    updateProperty();
                } else if (option == 15) {
                    deleteProperty();
                } else if (option == 16) {
                    displayAll();
                }
            } catch (NumberFormatException ex) {
                System.out.println("Rejected: Please enter a valid number.");
            } catch (IllegalArgumentException ex) {
                System.out.println("Rejected: " + ex.getMessage());
            } catch (IllegalStateException ex) {
                System.out.println("Rejected: " + ex.getMessage());
            }
            if (running) {
                input.readLine("Press Enter to continue...");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== " + company.getName() + " ===");
        System.out.println("1. Register an owner");
        System.out.println("2. Register a tenant");
        System.out.println("3. Register a zone");
        System.out.println("4. Register a building");
        System.out.println("5. Register a house");
        System.out.println("6. Register an apartment");
        System.out.println("7. Rent a property");
        System.out.println("8. Sell a property");
        System.out.println("9. Search properties");
        System.out.println("10. Report rentals and sales");
        System.out.println("11. Estimate rent and management");
        System.out.println("12. Update a client");
        System.out.println("13. Delete a client");
        System.out.println("14. Update a property");
        System.out.println("15. Delete a property");
        System.out.println("16. Display clients, properties, and agreements");
        System.out.println("0. Exit");
    }

    private static void registerClient(ClientRole role) {
        System.out.println();
        System.out.println("--- Register " + role + " ---");
        String id = input.readNonBlank("Id: ");
        String name = input.readNonBlank("Name: ");
        String email = input.readNonBlank("Email: ");
        String phone = input.readNonBlank("Phone: ");
        String address = input.readNonBlank("Address: ");
        company.registerClient(id, role, name, email, phone, address);
        System.out.println("Client registered.");
    }

    private static void registerZone() {
        System.out.println();
        System.out.println("--- Register zone ---");
        String id = input.readNonBlank("Zone id: ");
        String name = input.readNonBlank("Zone name: ");
        String answer = input.readNonBlank("Does this zone have rates? (y/n): ");
        boolean hasRates = answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes");
        double rentPerSquareMetre = 0;
        double managementRate = 0;
        if (hasRates) {
            rentPerSquareMetre = input.readDecimal("Rent per square metre: ");
            managementRate = input.readDecimal("Management rate (0.10 means 10%): ");
        }
        company.registerZone(id, name, hasRates, rentPerSquareMetre, managementRate);
        System.out.println("Zone registered.");
    }

    private static void registerBuilding() {
        System.out.println();
        System.out.println("--- Register building ---");
        String id = input.readNonBlank("Building id: ");
        String address = input.readNonBlank("Address: ");
        String city = input.readNonBlank("City: ");
        String zoneId = input.readNonBlank("Zone id: ");
        company.registerBuilding(id, address, city, zoneId);
        System.out.println("Building registered.");
    }

    private static void registerHouse() {
        System.out.println();
        System.out.println("--- Register house ---");
        String id = input.readNonBlank("House id: ");
        String address = input.readNonBlank("Address: ");
        String city = input.readNonBlank("City: ");
        String zoneId = input.readNonBlank("Zone id: ");
        String ownerId = input.readNonBlank("Owner id: ");
        double area = input.readDecimal("Area in square metres: ");
        int bedrooms = input.readWholeNumber("Bedrooms: ");
        ListingPurpose purpose = readPurpose();
        double price = input.readDecimal("Listed price: ");
        company.registerHouse(id, address, city, zoneId, ownerId, area, bedrooms, purpose, price);
        System.out.println("House registered.");
    }

    private static void registerApartment() {
        System.out.println();
        System.out.println("--- Register apartment ---");
        String buildingId = input.readNonBlank("Building id: ");
        String id = input.readNonBlank("Apartment id: ");
        String unitNumber = input.readNonBlank("Unit number: ");
        int floor = input.readWholeNumber("Floor: ");
        String zoneId = input.readNonBlank("Zone id: ");
        String ownerId = input.readNonBlank("Owner id: ");
        double area = input.readDecimal("Area in square metres: ");
        int bedrooms = input.readWholeNumber("Bedrooms: ");
        ListingPurpose purpose = readPurpose();
        double price = input.readDecimal("Listed price: ");
        company.registerApartment(buildingId, id, unitNumber, floor, zoneId, ownerId, area, bedrooms, purpose, price);
        System.out.println("Apartment registered.");
    }

    private static void rentProperty() {
        System.out.println();
        System.out.println("--- Rent a property ---");
        String propertyId = input.readNonBlank("Property id: ");
        String tenantId = input.readNonBlank("Tenant id: ");
        LocalDate startDate = input.readDate("Start date (yyyy-MM-dd): ");
        LocalDate endDate = input.readDate("End date (yyyy-MM-dd): ");
        double rentAmount = input.readDecimal("Agreed rent: ");
        RentalAgreement agreement = company.rentProperty(propertyId, tenantId, startDate, endDate, rentAmount);
        System.out.println("Rental recorded.");
        System.out.println("Commission: " + money(agreement.getCommission()));
        System.out.println("Owner receives: " + money(agreement.getNetAmount()));
    }

    private static void sellProperty() {
        System.out.println();
        System.out.println("--- Sell a property ---");
        String propertyId = input.readNonBlank("Property id: ");
        String sellerId = input.readNonBlank("Seller id: ");
        String buyerId = input.readNonBlank("Buyer id: ");
        double salePrice = input.readDecimal("Sale price: ");
        LocalDate saleDate = input.readDate("Sale date (yyyy-MM-dd): ");
        SaleAgreement agreement = company.sellProperty(propertyId, sellerId, buyerId, salePrice, saleDate);
        System.out.println("Sale recorded.");
        System.out.println("Commission: " + money(agreement.getCommission()));
        System.out.println("Seller receives: " + money(agreement.getNetAmount()));
        System.out.println("Buyer " + agreement.getBuyer().getId() + " is now the owner.");
    }

    private static void searchProperties() {
        System.out.println();
        System.out.println("--- Search properties ---");
        System.out.println("Leave a filter blank to skip it. Use at least two.");
        String zoneId = input.readOptional("Zone id: ");
        String bedroomsText = input.readOptional("Bedrooms: ");
        String minText = input.readOptional("Minimum price: ");
        String maxText = input.readOptional("Maximum price: ");
        String statusText = input.readOptional("Status (AVAILABLE, RENTED, or SOLD): ");

        int bedrooms = -1;
        if (!bedroomsText.isEmpty()) {
            bedrooms = Integer.parseInt(bedroomsText);
        }
        boolean useMinPrice = !minText.isEmpty();
        double minPrice = 0;
        if (useMinPrice) {
            minPrice = Double.parseDouble(minText);
        }
        boolean useMaxPrice = !maxText.isEmpty();
        double maxPrice = 0;
        if (useMaxPrice) {
            maxPrice = Double.parseDouble(maxText);
        }
        PropertyStatus status = readStatusFilter(statusText);

        ArrayList<Property> matches = company.searchProperties(zoneId, bedrooms, useMinPrice, minPrice, useMaxPrice, maxPrice, status);
        if (matches.isEmpty()) {
            System.out.println("No properties match.");
            return;
        }
        for (int i = 0; i < matches.size(); i++) {
            printProperty(matches.get(i));
        }
    }

    private static void reportTransactions() {
        System.out.println();
        System.out.println("--- Rental and sale report ---");
        LocalDate startDate = input.readDate("Start date (yyyy-MM-dd): ");
        LocalDate endDate = input.readDate("End date (yyyy-MM-dd): ");
        TransactionReport report = company.reportTransactions(startDate, endDate);
        if (report.getRentals().isEmpty() && report.getSales().isEmpty()) {
            System.out.println("No transactions in that period.");
            return;
        }
        System.out.println("Rentals:");
        if (report.getRentals().isEmpty()) {
            System.out.println("  None.");
        }
        for (int i = 0; i < report.getRentals().size(); i++) {
            printRental(report.getRentals().get(i));
        }
        System.out.println("Sales:");
        if (report.getSales().isEmpty()) {
            System.out.println("  None.");
        }
        for (int i = 0; i < report.getSales().size(); i++) {
            printSale(report.getSales().get(i));
        }
    }

    private static void estimateRent() {
        System.out.println();
        System.out.println("--- Estimate ---");
        String propertyId = input.readNonBlank("Property id: ");
        RentEstimate estimate = company.estimateRent(propertyId);
        System.out.println("Suggested rent: " + money(estimate.getSuggestedRent()));
        System.out.println("Management amount: " + money(estimate.getManagementAmount()));
        System.out.println("Owner amount: " + money(estimate.getOwnerAmount()));
    }

    private static void updateClient() {
        System.out.println();
        System.out.println("--- Update client ---");
        String id = input.readNonBlank("Client id: ");
        String name = input.readNonBlank("New name: ");
        String email = input.readNonBlank("New email: ");
        String phone = input.readNonBlank("New phone: ");
        String address = input.readNonBlank("New address: ");
        company.updateClient(id, name, email, phone, address);
        System.out.println("Client updated.");
    }

    private static void deleteClient() {
        System.out.println();
        System.out.println("--- Delete client ---");
        String id = input.readNonBlank("Client id: ");
        company.deleteClient(id);
        System.out.println("Client deleted.");
    }

    private static void updateProperty() {
        System.out.println();
        System.out.println("--- Update property ---");
        String id = input.readNonBlank("Property id: ");
        double area = input.readDecimal("New area: ");
        int bedrooms = input.readWholeNumber("New bedrooms: ");
        double price = input.readDecimal("New listed price: ");
        company.updateProperty(id, area, bedrooms, price);
        System.out.println("Property updated.");
    }

    private static void deleteProperty() {
        System.out.println();
        System.out.println("--- Delete property ---");
        String id = input.readNonBlank("Property id: ");
        company.deleteProperty(id);
        System.out.println("Property deleted.");
    }

    private static void displayAll() {
        System.out.println();
        System.out.println("--- Clients ---");
        ArrayList<Client> clients = company.getClients();
        if (clients.isEmpty()) {
            System.out.println("None.");
        }
        for (int i = 0; i < clients.size(); i++) {
            Client client = clients.get(i);
            System.out.println(client.getId() + " | " + client.getRole() + " | " + client.getName()
                    + " | " + client.getEmail() + " | " + client.getPhone() + " | " + client.getAddress());
        }

        System.out.println("--- Zones ---");
        ArrayList<Zone> zones = company.getZones();
        if (zones.isEmpty()) {
            System.out.println("None.");
        }
        for (int i = 0; i < zones.size(); i++) {
            Zone zone = zones.get(i);
            if (zone.hasRates()) {
                System.out.println(zone.getId() + " | " + zone.getName()
                        + " | rent/m2 " + money(zone.getRentPerSquareMetre())
                        + " | management rate " + money(zone.getManagementRate()));
            } else {
                System.out.println(zone.getId() + " | " + zone.getName() + " | no rate data");
            }
        }

        System.out.println("--- Properties ---");
        ArrayList<Property> properties = company.getProperties();
        if (properties.isEmpty()) {
            System.out.println("None.");
        }
        for (int i = 0; i < properties.size(); i++) {
            printProperty(properties.get(i));
        }

        System.out.println("--- Rental agreements ---");
        ArrayList<RentalAgreement> rentals = company.getRentals();
        if (rentals.isEmpty()) {
            System.out.println("None.");
        }
        for (int i = 0; i < rentals.size(); i++) {
            printRental(rentals.get(i));
        }

        System.out.println("--- Sale agreements ---");
        ArrayList<SaleAgreement> sales = company.getSales();
        if (sales.isEmpty()) {
            System.out.println("None.");
        }
        for (int i = 0; i < sales.size(); i++) {
            printSale(sales.get(i));
        }
    }

    private static void printProperty(Property property) {
        String extra = "";
        if (property instanceof Apartment) {
            Apartment apartment = (Apartment) property;
            extra = " | unit " + apartment.getUnitNumber() + " floor " + apartment.getFloor()
                    + " | building " + apartment.getBuilding().getId();
        }
        System.out.println(property.getId() + " | " + property.getKind() + " | " + property.getAddress()
                + ", " + property.getCity() + extra
                + " | zone " + property.getZone().getId()
                + " | owner " + property.getOwner().getId()
                + " | " + property.getStatus()
                + " | " + property.getListingPurpose()
                + " | price " + money(property.getPrice())
                + " | area " + property.getArea()
                + " | beds " + property.getBedrooms());
    }

    private static void printRental(RentalAgreement rental) {
        System.out.println(rental.getProperty().getId()
                + " | tenant " + rental.getTenant().getId()
                + " | " + rental.getStartDate() + " to " + rental.getEndDate()
                + " | rent " + money(rental.getRentAmount())
                + " | commission " + money(rental.getCommission())
                + " | owner receives " + money(rental.getNetAmount())
                + " | " + rental.getStatus());
    }

    private static void printSale(SaleAgreement sale) {
        System.out.println(sale.getProperty().getId()
                + " | seller " + sale.getSeller().getId()
                + " | buyer " + sale.getBuyer().getId()
                + " | " + sale.getSaleDate()
                + " | price " + money(sale.getSalePrice())
                + " | commission " + money(sale.getCommission())
                + " | seller receives " + money(sale.getNetAmount()));
    }

    private static ListingPurpose readPurpose() {
        System.out.println("1. Rent");
        System.out.println("2. Sale");
        System.out.println("3. Both");
        int choice = input.readInt("Listing: ", 1, 3);
        if (choice == 1) {
            return ListingPurpose.RENT;
        }
        if (choice == 2) {
            return ListingPurpose.SALE;
        }
        return ListingPurpose.BOTH;
    }

    private static PropertyStatus readStatusFilter(String text) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        if (text.equalsIgnoreCase("AVAILABLE")) {
            return PropertyStatus.AVAILABLE;
        }
        if (text.equalsIgnoreCase("RENTED")) {
            return PropertyStatus.RENTED;
        }
        if (text.equalsIgnoreCase("SOLD")) {
            return PropertyStatus.SOLD;
        }
        throw new IllegalArgumentException("Status must be AVAILABLE, RENTED, or SOLD.");
    }

    private static String money(double amount) {
        return String.format("%.2f", amount);
    }
}
