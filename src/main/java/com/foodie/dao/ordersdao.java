package com.foodie.dao;

import java.util.List;

import com.foodie.model.orders;


public interface ordersdao {
	
	public orders getallorder(int orderid);
	public List<orders> getall();
	public int addorders(orders o);
	
}
