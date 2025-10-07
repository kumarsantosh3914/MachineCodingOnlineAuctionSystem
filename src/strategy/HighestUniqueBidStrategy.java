package strategy;

import models.Auction;
import models.Bid;
import models.Buyer;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HighestUniqueBidStrategy implements WinnerSelectionStrategy {

    @Override
    public String selectWinner(Auction auction, Map<String, Buyer> buyers) {
        List<Bid> bids = auction.getBids();

        // Count the occurrence of each bid amount
        Map<Double, Long> bidCounts = bids.stream()
                .collect(Collectors.groupingBy(Bid::getAmount, Collectors.counting()));

        // filter unique bids and sort by amount descending
        List<Bid> uniqueBids = bids.stream()
                .filter(bid -> bidCounts.get(bid.getAmount()) == 1)
                .sorted((b1, b2) -> Double.compare(b2.getAmount(), b1.getAmount()))
                .collect(Collectors.toList());

        if(uniqueBids.isEmpty()) {
            return null;
        }

        Bid highestUniqueBid = uniqueBids.get(0);
        String winnerName = highestUniqueBid.getBuyerName();

        // buyers tie
        Buyer winner = buyers.get(winnerName);
        if(winner != null && winner.isPreferred()) {
            // Check if multiple preferred buyers have the same highest unique bid
            double winnerAmount = highestUniqueBid.getAmount();
            List<String> preferredWinners = uniqueBids.stream()
                    .filter(bid -> bid.getAmount() == winnerAmount)
                    .map(Bid::getBuyerName)
                    .filter(name -> buyers.get(name) != null && buyers.get(name).isPreferred())
                    .collect(Collectors.toList());

            if(preferredWinners.size() > 1) {
                // fall back to next highest unique bid
                if(uniqueBids.size() > 1) {
                    return uniqueBids.get(1).getBuyerName();
                }

                return null;
            }
        }

        return winnerName;
    }
}
