package commands;

import services.AuctionService;

public class CreateBidCommand implements Command {
    private final AuctionService auctionService;
    private final String buyerName;
    private final String auctionId;
    private final double bidAmount;
    private String result;

    public CreateBidCommand(AuctionService auctionService, String buyerName, String auctionId, double bidAmount) {
        this.auctionService = auctionService;
        this.buyerName = buyerName;
        this.auctionId = auctionId;
        this.bidAmount = bidAmount;
    }

    @Override
    public void execute() {
        auctionService.createBid(buyerName, auctionId, bidAmount);
        result = "Bid created: "+ buyerName + " bid " + bidAmount + " on " + auctionId;
    }

    @Override
    public String getResult() {
        return result;
    }
}
