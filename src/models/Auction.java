package models;

import java.util.ArrayList;
import java.util.List;

public class Auction {

    private final String id;
    private final double lowestBidLimit;
    private final double highestBidLimit;
    private final double participationCost;
    private final String sellerName;
    private final List<Bid> bids;
    private boolean closed;

    public Auction(String id, double lowestBidLimit, double highestBidLimit, double participationCost, String sellerName) {
        this.id = id;
        this.lowestBidLimit = lowestBidLimit;
        this.highestBidLimit = highestBidLimit;
        this.participationCost = participationCost;
        this.sellerName = sellerName;
        this.bids = new ArrayList<>();
        this.closed = false;
    }

    public  String getId() {
        return id;
    }

    public double getLowestBidLimit() {
        return lowestBidLimit;
    }

    public double getHighestBidLimit() {
        return highestBidLimit;
    }

    public double getParticipationCost() {
        return participationCost;
    }

    public  String getSellerName() {
        return sellerName;
    }

    public void addBid(Bid bid) {
        bids.add(bid);
    }

    public void removeBid(Bid bid) {
        bids.remove(bid);
    }

    public boolean isClosed() {
        return closed;
    }

    public void setClosed() {
        this.closed = true;
    }

    public double getAverageBidLimit() {
        return (lowestBidLimit + highestBidLimit) / 2.0;
    }

    public List<Bid> getBids() {
        return new ArrayList<>();
    }
}
