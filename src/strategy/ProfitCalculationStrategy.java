package strategy;

import models.Auction;

public interface ProfitCalculationStrategy {

    double calculateProfit(Auction auction, String winnerName, double winningBidAmount);
}
