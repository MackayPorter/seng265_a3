package Model;

public abstract class Agreement {
    // Sale commission is a flat 3%.
    public static final double SALE_COMMISSION_RATE = 0.03;

    private Property property;
    private double commission;
    private double netAmount;

    protected Agreement(Property property, double commission, double netAmount) {
        if (property == null) {
            throw new IllegalArgumentException("Property cannot be empty.");
        }
        this.property = property;
        this.commission = commission;
        this.netAmount = netAmount;
    }

    public Property getProperty() {
        return property;
    }

    public double getCommission() {
        return commission;
    }

    public double getNetAmount() {
        return netAmount;
    }
}
