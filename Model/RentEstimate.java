package Model;

public class RentEstimate {
    private double suggestedRent;
    private double managementAmount;
    private double ownerAmount;

    public RentEstimate(double suggestedRent, double managementAmount, double ownerAmount) {
        this.suggestedRent = suggestedRent;
        this.managementAmount = managementAmount;
        this.ownerAmount = ownerAmount;
    }

    public double getSuggestedRent() {
        return suggestedRent;
    }

    public double getManagementAmount() {
        return managementAmount;
    }

    public double getOwnerAmount() {
        return ownerAmount;
    }
}
