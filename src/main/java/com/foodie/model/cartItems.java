package com.foodie.model;

public class cartItems {

    private int itemid;
    private String itemname;
    private int quantity;
    private int itemprice;

    public cartItems() {}

    public cartItems(int itemid, String itemname, int quantity, int itemprice) {
        this.itemid = itemid;
        this.itemname = itemname;
        this.quantity = quantity;
        this.itemprice = itemprice;
    }

    public int getItemid() {
        return itemid;
    }

    public String getItemname() {
        return itemname;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getItemprice() {
        return itemprice;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
