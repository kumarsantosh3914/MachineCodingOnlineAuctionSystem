import commands.*;
import services.AuctionService;
import services.UserService;
import strategy.HighestUniqueBidStrategy;
import strategy.ProfitCalculationStrategy;
import strategy.StandardProfitCalculationStrategy;
import strategy.WinnerSelectionStrategy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        WinnerSelectionStrategy winnerStrategy = new HighestUniqueBidStrategy();
        ProfitCalculationStrategy profitStrategy = new StandardProfitCalculationStrategy();
        AuctionService auctionService = new AuctionService(userService, winnerStrategy, profitStrategy);

        System.out.println("=== Test Case 1: Valid Bidding and Winner ===");
        testCase1(userService, auctionService);

        System.out.println("\n=== Test Case 2: No Winner ===");
        testCase2(userService, auctionService);
    }

    private static void testCase1(UserService userService, AuctionService auctionService) {
        try {
            // Using Command Pattern - Direct execution
            Command addBuyer1 = new AddBuyerCommand(userService, "buyer1");
            addBuyer1.execute();
            System.out.println("✓ " + addBuyer1.getResult());

            Command addBuyer2 = new AddBuyerCommand(userService, "buyer2");
            addBuyer2.execute();
            System.out.println("✓ " + addBuyer2.getResult());

            Command addBuyer3 = new AddBuyerCommand(userService, "buyer3");
            addBuyer3.execute();
            System.out.println("✓ " + addBuyer3.getResult());

            Command addSeller = new AddSellerCommand(userService, "seller1");
            addSeller.execute();
            System.out.println("✓ " + addSeller.getResult());

            Command createAuction = new CreateAuctionCommand(auctionService, "A1", 10, 50, 1, "seller1");
            createAuction.execute();
            System.out.println("✓ " + createAuction.getResult());

            Command createBid1 = new CreateBidCommand(auctionService, "buyer1", "A1", 17);
            createBid1.execute();
            System.out.println("✓ " + createBid1.getResult());

            Command createBid2 = new CreateBidCommand(auctionService, "buyer2", "A1", 15);
            createBid2.execute();
            System.out.println("✓ " + createBid2.getResult());

            Command updateBid = new UpdateBidCommand(auctionService, "buyer2", "A1", 19);
            updateBid.execute();
            System.out.println("✓ " + updateBid.getResult());

            Command createBid3 = new CreateBidCommand(auctionService, "buyer3", "A1", 19);
            createBid3.execute();
            System.out.println("✓ " + createBid3.getResult());

            CloseAuctionCommand closeCmd = new CloseAuctionCommand(auctionService, "A1");
            closeCmd.execute();
            System.out.println("✓ " + closeCmd.getResult());

            GetProfitCommand profitCmd = new GetProfitCommand(auctionService, "seller1", "A1");
            profitCmd.execute();
            System.out.println("✓ " + profitCmd.getResult());
            System.out.println("Expected: 17 + (3 * 0.2 * 1) - ((10 + 50)/2) = -12.4");
            System.out.println("Calculated: " + profitCmd.getProfit());

        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }

    private static void testCase2(UserService userService, AuctionService auctionService) {
        try {
            Command addSeller = new AddSellerCommand(userService, "seller2");
            addSeller.execute();
            System.out.println("✓ " + addSeller.getResult());

            Command createAuction = new CreateAuctionCommand(auctionService, "A2", 5, 20, 2, "seller2");
            createAuction.execute();
            System.out.println("✓ " + createAuction.getResult());

            // This should fail
            Command invalidBid = new CreateBidCommand(auctionService, "buyer3", "A2", 25);
            invalidBid.execute();
            System.out.println("✓ " + invalidBid.getResult());

        } catch (Exception e) {
            System.out.println("✗ Error (expected): " + e.getMessage());
        }

        try {
            Command createBid = new CreateBidCommand(auctionService, "buyer2", "A2", 5);
            createBid.execute();
            System.out.println("✓ " + createBid.getResult());

            CloseAuctionCommand closeCmd = new CloseAuctionCommand(auctionService, "A2");
            closeCmd.execute();
            System.out.println("✓ " + closeCmd.getResult());

            GetProfitCommand profitCmd = new GetProfitCommand(auctionService, "seller2", "A2");
            profitCmd.execute();
            System.out.println("✓ " + profitCmd.getResult());
            System.out.println("Expected profit (no winner): 1 * 0.2 * 2 = 0.4");

        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
}