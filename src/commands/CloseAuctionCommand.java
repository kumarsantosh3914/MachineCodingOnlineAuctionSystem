package commands;

import services.AuctionService;

public class CloseAuctionCommand implements Command {
    private final AuctionService auctionService;
    private final String auctionId;
    private String winner;
    private String result;

    public  CloseAuctionCommand(AuctionService auctionService, String auctionId) {
        this.auctionService = auctionService;
        this.auctionId = auctionId;
    }

    @Override
    public void execute() {
        winner = auctionService.closeAuction(auctionId);
        result = "Auction closed: " + auctionId + ", Winner: " + (winner != null ? winner : "No winner");
    }

    @Override
    public String getResult() {
        return result;
    }

    public  String getWinner() {
        return winner;
    }
}
