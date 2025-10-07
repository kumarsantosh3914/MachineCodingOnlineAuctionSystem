package models;

public class Buyer extends User {
    private int auctionParticipationCount;

    public Buyer(String name) {
        super(name);
        this.auctionParticipationCount = 0;
    }

    public void incrementParticipationCount() {
        this.auctionParticipationCount++;
    }

    public int getAuctionParticipationCount() {
        return auctionParticipationCount;
    }

    // Buyers who participate in more than 2 auction, marked as preferred buyers
    public boolean isPreferred() {
        return auctionParticipationCount > 2;
    }
}
