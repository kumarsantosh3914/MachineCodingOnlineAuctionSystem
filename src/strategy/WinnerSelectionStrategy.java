package strategy;

import models.Auction;
import models.Buyer;

import java.util.Map;

public interface WinnerSelectionStrategy {

    String selectWinner(Auction auction, Map<String, Buyer> buyers);
}
