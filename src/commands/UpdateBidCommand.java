package commands;

import services.AuctionService;

public class UpdateBidCommand implements Command {
    private final AuctionService auctionService;
    private final String buyerName;
    private final String auctionId;
    private final double newBidAmount;
    private String result;

    public UpdateBidCommand(AuctionService auctionService, String buyerName, String auctionId, double newBidAmount) {
        this.auctionService = auctionService;
        this.buyerName = buyerName;
        this.auctionId = auctionId;
        this.newBidAmount = newBidAmount;
    }

    @Override
    public void execute() {
        auctionService.updateBid(buyerName, auctionId, newBidAmount);
        result = "Bid updated: " + buyerName + " new bid " + newBidAmount + " on " + auctionId;
    }

    @Override
    public String getResult() {
        return result;
    }
}
