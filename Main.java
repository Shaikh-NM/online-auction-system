import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Main {
    private static final int DEFAULT_BUDGET = 1000;

    static final class Buyer {
        final String buyerId;
        int budget;
        Set<String> participatedAuctions = new HashSet<>();

        public Buyer(String buyerId, int... budget) {
            this.buyerId = buyerId;
            this.budget = budget.length > 0 ? budget[0] : DEFAULT_BUDGET;
        }
    }

    static final class Seller {
        final String sellerId;
        Set<String> createdAuctions = new HashSet<>();

        public Seller(String sellerId) {
            this.sellerId = sellerId;
        }
    }

    static final class Auction {
        String auctionId;
        int minBid;
        int maxBid;
        String sellerId;

        boolean isActive = true;
        Map<String, Integer> bids = new TreeMap<>();
        WinnerSelectionStrategy strategy;

        public Auction(String auctionId, int low, int high, String sellerId) {
            this.auctionId = auctionId;
            this.minBid = low;
            this.maxBid = high;
            this.sellerId = sellerId;
        }

        public void setWinnerSelectionStrategy(WinnerSelectionStrategy strategy) {
            this.strategy = strategy;
        }
    }

    interface WinnerSelectionStrategy {
        String findWinner();
    }

    boolean addBuyer(String BuyerId, int budget){
        return true;
    }

    boolean addSeller(String SellerId){
        return true;
    }

    boolean createAuction(String auctionId, int minBid, int maxBid, String sellerId){
        return true;
    }

    boolean createBid(String buyerId, String auctionId, int bid){
        return true;
    }

    boolean updateBid(String buyerId, String auctionId, int bid){
        return true;
    }

    boolean withdrawBid(String buyerId, String auctionId){
        return true;
    }

    boolean closeAuction(String auctionId){
        return true;
    }
}
