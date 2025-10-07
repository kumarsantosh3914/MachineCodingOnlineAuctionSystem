package strategy;

import models.Auction;

public class StandardProfitCalculationStrategy implements ProfitCalculationStrategy {

    @Override
    public double calculateProfit(Auction auction, String winnerName, double winningBidAmount) {
        int numberOfBidders = (int) auction.getBids().stream()
                .map(bid -> bid.getBuyerName())
                .distinct()
                .count();

        double profit = numberOfBidders * 0.2 * auction.getParticipationCost();
        if(winnerName != null) {
            return winningBidAmount + profit - auction.getAverageBidLimit();
        }
        else {
            return profit;
        }
    }
}
