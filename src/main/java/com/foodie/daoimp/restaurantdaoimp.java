package com.foodie.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.foodie.DB.dbconnection;
import com.foodie.dao.restaurantdao;
import com.foodie.model.restaurant;

public class restaurantdaoimp implements restaurantdao {
	@Override
	public void AddRestaurantId(restaurant res) {
		String sql="insert into restaurant(restaurantid,name,cuisinetype,deliverytime,address,adminuserid,rating,isactive,imagepath) values(?,?,?,?,?,?,?,?,?)";
		Connection conn = dbconnection.getconnection();
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, res.getRestaurantId());
			pstmt.setString(2, res.getName());
			pstmt.setString(3, res.getCuisineType());
			pstmt.setString(4, res.getDeliveryTime());
			pstmt.setString(5, res.getAddress());
			pstmt.setString(6, res.getAdminUserId());
			pstmt.setString(7, res.getRating());
			pstmt.setBoolean(8, res.isActive());
			pstmt.setString(9, res.getImagePath());
			pstmt.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void updateRestaurant(restaurant r) {
		String sql = "update restaurant set cuisinetype=?,address=?,rating=? where restaurantid = ?";
		Connection conn = dbconnection.getconnection();
		try {
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, r.getCuisineType());
			stmt.setString(2, r.getAddress());
			stmt.setString(3, r.getRating());
			stmt.setInt(4, r.getRestaurantId());
			stmt.executeUpdate();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	@Override
	public restaurant getResturant(int restaurantId) {
		
		String sql ="select * from restaurant where restaurantid = ? ";
		restaurant r= null;
		Connection conn= dbconnection.getconnection();
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, restaurantId);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next())
			{
				int id = res.getInt("restaurantid");
				String name = res.getString("name");
				String cuisine = res.getString("cuisinetype");
				String delivery = res.getString("deliverytime");
				String address = res.getString("address");
				String adminid = res.getString("adminuserid");
				String rating = res.getString("rating");
				boolean isactive = res.getBoolean("isactive");
			r = new restaurant(id, name, cuisine, delivery, address, adminid, rating, isactive);
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				return r;
	}
	@Override
	public void DeleteResturant(restaurant r) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public List<restaurant> getAllRestaurant() {
		String sql = "select * from restaurant";
		List<restaurant> li = new ArrayList<restaurant>();
		Connection conn = dbconnection.getconnection();
		try {
			PreparedStatement pst = conn.prepareStatement(sql);
			ResultSet res = pst.executeQuery();
			while(res.next())
			{
				restaurant r = new restaurant();
				r.setRestaurantId(res.getInt("restaurantid"));
				r.setName(res.getString("name"));
				r.setCuisineType(res.getString("cuisinetype"));
				r.setDeliveryTime(res.getString("deliverytime"));
				r.setAddress(res.getString("address"));
				r.setAdminUserId(res.getString("adminuserid"));
				r.setRating(res.getString("rating"));
				r.setActive(res.getBoolean("isactive"));
				r.setImagePath(res.getString("imagepath"));
				li.add(r);
				
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return li;
	}

	
	
	
	
	
	
}
