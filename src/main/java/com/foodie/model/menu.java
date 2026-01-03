package com.foodie.model;

public class menu {
	private int menuid;
	private int restaurantid;
	private String itemname;
	private String description;
	private String price;
	private String rating;
	private String imagepath;
	
	
	public menu() {
		// TODO Auto-generated constructor stub
	}

	public menu(int menuid,int restaurantid,String itemname, String description, String price, String rating, String imagepath) {
		super();
		this.menuid=menuid;
		this.restaurantid = restaurantid;
		this.itemname = itemname;
		this.description = description;
		this.price = price;
		this.rating = rating;
		this.imagepath = imagepath;
	}

	public int getMenuid() {
		return menuid;
	}

	public void setMenuid(int menuid) {
		this.menuid = menuid;
	}

	public int getRestaurantid() {
		return restaurantid;
	}

	public void setRestaurantid(int restaurantid) {
		this.restaurantid = restaurantid;
	}

	public String getItemname() {
		return itemname;
	}

	public void setItemname(String itemname) {
		this.itemname = itemname;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public String getImagepath() {
		return imagepath;
	}

	public void setImagepath(String imagepath) {
		this.imagepath = imagepath;
	}

	@Override
	public String toString() {
		return "menu [menuid=" + menuid + ", restaurantid=" + restaurantid + ", itemname=" + itemname + ", description="
				+ description + ", price=" + price + ", rating=" + rating + ", imagepath=" + imagepath + "]";
	}

	
	
	

}
