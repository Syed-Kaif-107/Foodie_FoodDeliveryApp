package com.foodie.model;

public class orderitems {
	private int orderitemid;
	private int orderid;
	private int menuid;
	private String itemname;
	private int quantity;
	private double totalprice;
	private String menuitem;
	
	public orderitems() {
		// TODO Auto-generated constructor stub
	}
	
	public orderitems(int orderitemid, int orderid, int menuid, String itemname, int quantity, double totalprice,
			String menuitem) {
		super();
		this.orderitemid = orderitemid;
		this.orderid = orderid;
		this.menuid = menuid;
		this.itemname = itemname;
		this.quantity = quantity;
		this.totalprice = totalprice;
		this.menuitem = menuitem;
	}

	public int getOrderitemid() {
		return orderitemid;
	}

	public void setOrderitemid(int orderitemid) {
		this.orderitemid = orderitemid;
	}

	public int getOrderid() {
		return orderid;
	}

	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}

	public int getMenuid() {
		return menuid;
	}

	public void setMenuid(int menuid) {
		this.menuid = menuid;
	}

	public String getItemname() {
		return itemname;
	}

	public void setItemname(String itemname) {
		this.itemname = itemname;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getTotalprice() {
		return totalprice;
	}

	public void setTotalprice(double totalprice) {
		this.totalprice = totalprice;
	}

	public String getMenuitem() {
		return menuitem;
	}

	public void setMenuitem(String menuitem) {
		this.menuitem = menuitem;
	}

	@Override
	public String toString() {
		return "orderitems [orderitemid=" + orderitemid + ", orderid=" + orderid + ", menuid=" + menuid + ", itemname="
				+ itemname + ", quantity=" + quantity + ", totalprice=" + totalprice + ", menuitem=" + menuitem + "]";
	}
	
	

}
