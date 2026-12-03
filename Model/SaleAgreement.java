package Model;

import java.time.LocalDate;

public class SaleAgreement extends Agreement {
    private Client seller;
    private Client buyer;
    private double salePrice;
    private LocalDate saleDate;

    public SaleAgreement(Property property, Client seller, Client buyer, double salePrice, LocalDate saleDate) {
        super(property, saleCommission(salePrice), salePrice - saleCommission(salePrice));
        if (seller == null) {
            throw new IllegalArgumentException("Seller cannot be empty.");
        }
        if (buyer == null) {
            throw new IllegalArgumentException("Buyer cannot be empty.");
        }
        if (saleDate == null) {
            throw new IllegalArgumentException("Sale date is required.");
        }
        this.seller = seller;
        this.buyer = buyer;
        this.salePrice = salePrice;
        this.saleDate = saleDate;
    }

    private static double saleCommission(double salePrice) {
        if (!Double.isFinite(salePrice) || salePrice <= 0) {
            throw new IllegalArgumentException("Sale price must be greater than zero.");
        }
        return salePrice * SALE_COMMISSION_RATE;
    }

    public Client getSeller() {
        return seller;
    }

    public Client getBuyer() {
        return buyer;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }
}
