package models;

public class Bid {
    private final String buyerName;
    private final String auctionId;
    private double amount;

    public Bid(String buyerName, String auctionId, double amount) {
        this.buyerName = buyerName;
        this.auctionId = auctionId;
        this.amount = amount;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public String getAuctionId() {
        return auctionId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
