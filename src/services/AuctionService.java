package services;

import models.Auction;
import models.Bid;
import models.Buyer;
import strategy.ProfitCalculationStrategy;
import strategy.WinnerSelectionStrategy;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AuctionService {

    private final Map<String, Auction> auctions;
    private final UserService userService;
    private final WinnerSelectionStrategy winnerSelectionStrategy;
    private final ProfitCalculationStrategy profitCalculationStrategy;

    public AuctionService(UserService userService, WinnerSelectionStrategy winnerSelectionStrategy, ProfitCalculationStrategy profitCalculationStrategy) {
        this.auctions = new HashMap<>();
        this.userService = userService;
        this.winnerSelectionStrategy = winnerSelectionStrategy;
        this.profitCalculationStrategy = profitCalculationStrategy;
    }

    public void createAuction(String id, double lowestBid, double highestBid, double participationCost, String sellerName) {
        if(userService.getSeller(sellerName) == null) {
            throw new IllegalArgumentException("Seller not found");
        }

        if(auctions.containsKey(id)) {
            throw new IllegalArgumentException("Auction already exists");
        }

        Auction auction = new Auction(id, lowestBid, highestBid, participationCost, sellerName);
        auctions.put(id, auction);
    }

    public void createBid(String buyerName, String auctionId, double bidAmount) {
        Auction auction = auctions.get(auctionId);

        if(auction == null) {
            throw new IllegalArgumentException("Auction not found");
        }

        if(auction.isClosed()) {
            throw new IllegalArgumentException("Auction is closed");
        }

        Buyer buyer = userService.getBuyer(buyerName);
        if(buyer == null) {
            throw new IllegalArgumentException("Buyer not found");
        }

        if(bidAmount < auction.getLowestBidLimit() || bidAmount > auction.getHighestBidLimit()) {
            throw new IllegalArgumentException("Invalid bid amount");
        }

        // check if buyer already has a bid in this auction
        boolean hasBid = auction.getBids().stream()
                .anyMatch(bid -> bid.getBuyerName().equals(buyerName));

        if(!hasBid) {
            buyer.incrementParticipationCount();
        }

        Bid bid = new Bid(buyerName, auctionId, bidAmount);
        auction.addBid(bid);
    }

    public void updateBid(String buyerName, String auctionId, double newBidAmount) {
        Auction auction = auctions.get(auctionId);
        if(auction == null) {
            throw new IllegalArgumentException("Auction not found");
        }

        if(auction.isClosed()) {
            throw new IllegalArgumentException("Auction is closed");
        }

        if(newBidAmount < auction.getLowestBidLimit() || newBidAmount > auction.getHighestBidLimit()) {
            throw new IllegalArgumentException("Invalid bid amount");
        }

        Optional<Bid> existingBid = auction.getBids().stream()
                .filter(bid -> bid.getBuyerName().equals(buyerName))
                .findFirst();

        if(existingBid.isPresent()) {
            existingBid.get().setAmount(newBidAmount);
        } else {
            throw new IllegalArgumentException("No bid found for this buyer: " + buyerName);
        }
    }

    public void withdrawBid(String buyerName, String auctionId) {
        Auction auction = auctions.get(auctionId);

        if(auction == null) {
            throw new IllegalArgumentException("Auction not found");
        }

        if(auction.isClosed()) {
            throw new IllegalArgumentException("Auction is closed");
        }

        auction.getBids().removeIf(bid -> bid.getBuyerName().equals(buyerName));
    }

    public String closeAuction(String auctionId) {
        Auction auction = auctions.get(auctionId);

        if(auction == null) {
            throw new IllegalArgumentException("Auction not found");
        }

        if(auction.isClosed()) {
            throw new IllegalArgumentException("Auction is closed");
        }

        auction.setClosed();

        return winnerSelectionStrategy.selectWinner(auction, userService.getAllBuyers());
    }

    public double getProfit(String sellerName, String auctionId) {
        Auction auction = auctions.get(auctionId);

        if(auction == null) {
            throw new IllegalArgumentException("Auction not found");
        }

        if(!auction.getSellerName().equals(sellerName)) {
            throw new IllegalArgumentException("Seller not found");
        }

        if(!auction.isClosed()) {
            throw new IllegalArgumentException("Auction is not closed yet");
        }

        String winner = winnerSelectionStrategy.selectWinner(auction, userService.getAllBuyers());
        double winningBid = 0;

        if(winner != null) {
            Optional<Bid> winningBidOpt = auction.getBids().stream()
                    .filter(bid -> bid.getBuyerName().equals(bid.getBuyerName()))
                    .findFirst();

            if(winningBidOpt.isPresent()) {
                winningBid = winningBidOpt.get().getAmount();
            }
        }

        return profitCalculationStrategy.calculateProfit(auction, winner, winningBid);
    }
}
