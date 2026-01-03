package com.foodie.dao;

import java.util.List;

import com.foodie.model.menu;

public interface menudao {
	public List<menu> getallmenu(int restaurantid);
	public menu getallmenuid(int menuid);


}
