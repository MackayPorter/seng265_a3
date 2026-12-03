package Model;

import java.util.ArrayList;

public class TransactionReport {
    private ArrayList<RentalAgreement> rentals;
    private ArrayList<SaleAgreement> sales;

    public TransactionReport(ArrayList<RentalAgreement> rentals, ArrayList<SaleAgreement> sales) {
        this.rentals = rentals;
        this.sales = sales;
    }

    public ArrayList<RentalAgreement> getRentals() {
        return rentals;
    }

    public ArrayList<SaleAgreement> getSales() {
        return sales;
    }
}
