package Model;

import java.time.LocalDate;

public class RentalAgreement extends Agreement {
    private Client tenant;
    private LocalDate startDate;
    private LocalDate endDate;
    private double rentAmount;
    private AgreementStatus status;

    public RentalAgreement(Property property, Client tenant, LocalDate startDate, LocalDate endDate, double rentAmount) {
        super(property, rentCommission(property, rentAmount), rentAmount - rentCommission(property, rentAmount));
        if (tenant == null) {
            throw new IllegalArgumentException("Tenant cannot be empty.");
        }
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date are required.");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date is before the start date.");
        }
        this.tenant = tenant;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentAmount = rentAmount;
        this.status = AgreementStatus.ACTIVE;
    }

    private static double rentCommission(Property property, double rentAmount) {
        if (!Double.isFinite(rentAmount) || rentAmount <= 0) {
            throw new IllegalArgumentException("Rent must be greater than zero.");
        }
        if (property == null || property.getZone() == null || !property.getZone().hasRates()) {
            throw new IllegalArgumentException("Zone has no rate data.");
        }
        // Rent commission uses the zone management rate. 0.10 means 10%.
        return rentAmount * property.getZone().getManagementRate();
    }

    public Client getTenant() {
        return tenant;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getRentAmount() {
        return rentAmount;
    }

    public AgreementStatus getStatus() {
        return status;
    }
}
