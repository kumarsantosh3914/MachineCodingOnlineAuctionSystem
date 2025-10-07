package commands;

import services.AuctionService;

public class WithdrawBidCommand implements Command {
    private final AuctionService auctionService;
    private final String buyerName;
    private final String auctionId;
    private String result;

    public  WithdrawBidCommand(AuctionService auctionService, String buyerName, String auctionId) {
        this.auctionService = auctionService;
        this.buyerName = buyerName;
        this.auctionId = auctionId;
    }

    @Override
    public void execute() {
        auctionService.withdrawBid(buyerName, auctionId);
        result = "Bid withdraw: " + buyerName + " from " + auctionId;
    }

    @Override
    public String getResult() {
        return result;
    }
}
