package com.foodie.model;

import java.util.HashMap;
import java.util.Map;

public class cart {

    private Map<Integer, cartItems> items;

    public cart() {
        this.items = new HashMap<>();
    }

    public Map<Integer, cartItems> getItems() {
        return items;
    }

    public void add(cartItems item) {
        int itemid = item.getItemid();

        if (items.containsKey(itemid)) {
            cartItems existing = items.get(itemid);
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
        } else {
            items.put(itemid, item);
        }
    }

    public void update(int itemid, int quantity) {
        if (items.containsKey(itemid)) {
            if (quantity <= 0) {
                items.remove(itemid);
            } else {
                items.get(itemid).setQuantity(quantity);
            }
        }
    }

    public void remove(int itemid) {
        items.remove(itemid);
    }

    public double gettotalprice() {
        double total = 0;
        for (cartItems item : items.values()) {
            total += item.getItemprice() * item.getQuantity();
        }
        return total;
    }
}
