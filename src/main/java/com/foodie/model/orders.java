package com.foodie.model;

import java.sql.Timestamp;

public class orders {
	private int orderid;
	private int userid;
	private int restaurantid;
	private String address;
	private String payment;
	private String status;
	private Timestamp order_date;
	private double total_amount;
	
	public orders() {
	}

	public orders(int orderid, int userid, int restaurantid, String address, String payment, String status,
			Timestamp order_date, double total_amount) {
		super();
		this.orderid = orderid;
		this.userid = userid;
		this.restaurantid = restaurantid;
		this.address = address;
		this.payment = payment;
		this.status = status;
		this.order_date = order_date;
		this.total_amount = total_amount;
	}

	public int getOrderid() {
		return orderid;
	}

	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public int getRestaurantid() {
		return restaurantid;
	}

	public void setRestaurantid(int restaurantid) {
		this.restaurantid = restaurantid;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPayment() {
		return payment;
	}

	public void setPayment(String payment) {
		this.payment = payment;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Timestamp getOrder_date() {
		return order_date;
	}

	public void setOrder_date(Timestamp order_date) {
		this.order_date = order_date;
	}

	public double getTotal_amount() {
		return total_amount;
	}

	public void setTotal_amount(double total_amount) {
		this.total_amount = total_amount;
	}

	@Override
	public String toString() {
		return "orders [orderid=" + orderid + ", userid=" + userid + ", restaurantid=" + restaurantid + ", address="
				+ address + ", payment=" + payment + ", status=" + status + ", order_date=" + order_date
				+ ", total_amount=" + total_amount + "]";
	}
	
	
	

}
