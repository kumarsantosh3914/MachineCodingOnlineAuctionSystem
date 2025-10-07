package commands;

import services.AuctionService;

public class CreateAuctionCommand implements Command {
    private final AuctionService auctionService;
    private final String id;
    private final double lowestBid;
    private final double highestBid;
    private final double participationCost;
    private final String sellerName;
    private String result;

    public  CreateAuctionCommand(AuctionService auctionService, String id, double lowestBid, double highestBid, double participationCost, String sellerName) {
        this.auctionService = auctionService;
        this.id = id;
        this.lowestBid = lowestBid;
        this.highestBid = highestBid;
        this.participationCost = participationCost;
        this.sellerName = sellerName;
    }

    @Override
    public void execute() {
        auctionService.createAuction(id, lowestBid, highestBid, participationCost, sellerName);
        result = "Auction created: " + id;
    }

    @Override
    public String getResult() {
        return result;
    }
}
