package Model;

public class Zone {
    private String id;
    private String name;
    private boolean hasRates;
    private double rentPerSquareMetre;
    private double managementRate;

    public Zone(String id, String name, boolean hasRates, double rentPerSquareMetre, double managementRate) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Zone id cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Zone name cannot be empty.");
        }
        if (hasRates) {
            if (!Double.isFinite(rentPerSquareMetre) || rentPerSquareMetre <= 0) {
                throw new IllegalArgumentException("Rent per square metre must be greater than zero.");
            }
            if (!Double.isFinite(managementRate) || managementRate < 0 || managementRate > 1) {
                throw new IllegalArgumentException("Management rate must be between 0 and 1.");
            }
        }

        this.id = id.trim();
        this.name = name.trim();
        this.hasRates = hasRates;
        if (hasRates) {
            this.rentPerSquareMetre = rentPerSquareMetre;
            this.managementRate = managementRate;
        } else {
            this.rentPerSquareMetre = 0;
            this.managementRate = 0;
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean hasRates() {
        return hasRates;
    }

    public double getRentPerSquareMetre() {
        return rentPerSquareMetre;
    }

    public double getManagementRate() {
        return managementRate;
    }
}
