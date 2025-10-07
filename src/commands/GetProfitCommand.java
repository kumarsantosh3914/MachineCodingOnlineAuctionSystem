package commands;

import services.AuctionService;

public class GetProfitCommand implements Command {
    private final AuctionService auctionService;
    private final String sellerName;
    private final String auctionId;
    private double profit;
    private String result;

    public GetProfitCommand(AuctionService auctionService, String sellerName, String auctionId) {
        this.auctionService = auctionService;
        this.sellerName = sellerName;
        this.auctionId = auctionId;
    }

    @Override
    public void execute() {
        profit = auctionService.getProfit(sellerName, auctionId);
        result = "Profit for " + sellerName + " on auction " + auctionId + ": " + profit;
    }

    @Override
    public String getResult() {
        return result;
    }

    public double getProfit() {
        return profit;
    }
}
