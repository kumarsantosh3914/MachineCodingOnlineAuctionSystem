package services;

import models.Buyer;
import models.Seller;

import java.util.HashMap;
import java.util.Map;

public class UserService {

    private final Map<String, Buyer> buyers;
    private final Map<String, Seller> sellers;

    public UserService() {
        this.buyers = new HashMap<>();
        this.sellers = new HashMap<>();
    }

    public void addBuyer(String name) {
        if(!buyers.containsKey(name)) {
            buyers.put(name, new Buyer(name));
        }
    }

    public void addSeller(String name) {
        if(!sellers.containsKey(name)) {
            sellers.put(name, new Seller(name));
        }
    }

    public Buyer getBuyer(String name) {
        return buyers.get(name);
    }

    public  Seller getSeller(String name) {
        return sellers.get(name);
    }

    public Map<String, Buyer> getAllBuyers() {
        return new HashMap<>(buyers);
    }
}
