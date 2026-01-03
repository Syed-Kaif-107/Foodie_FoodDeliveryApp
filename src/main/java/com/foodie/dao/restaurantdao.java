package com.foodie.dao;
import java.util.List;

import com.foodie.model.restaurant;

public interface restaurantdao {
	void AddRestaurantId(restaurant r);
	void updateRestaurant(restaurant r);
	restaurant getResturant(int restaurantId);
	void DeleteResturant(restaurant r);
	public List<restaurant>getAllRestaurant();
}
