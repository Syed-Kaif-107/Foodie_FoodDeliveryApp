package com.foodie.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.foodie.DB.dbconnection;
import com.foodie.dao.menudao;
import com.foodie.model.menu;

public class menudaoimp implements menudao {
	@Override
	public List<menu> getallmenu(int restaurantid) {
		List<menu> list = new ArrayList<menu>();
		String sql = "select * from menu where restaurantid=?";
		Connection conn = dbconnection.getconnection();
		try {
			PreparedStatement pst = conn.prepareStatement(sql);
			pst.setInt(1, restaurantid);
			ResultSet res = pst.executeQuery();
			while(res.next())
			{
				menu m = new menu();
				m.setMenuid(res.getInt("menuid"));
				m.setRestaurantid(res.getInt("restaurantid"));
				m.setItemname(res.getString("itemname"));
				m.setDescription(res.getString("description"));
				m.setPrice(res.getString("price"));
				m.setRating(res.getString("rating"));
				m.setImagepath(res.getString("imagepath"));
				
				list.add(m);
		
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public menu getallmenuid(int menuid) {
		String sql = "select * from menu where menuid = ?";
		Connection conn = dbconnection.getconnection();
		menu menu1=null;
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, menuid);
			ResultSet res = pstmt.executeQuery();
			if(res.next())
			{
				int menu = res.getInt("menuid");
				String itemname = res.getString("itemname");
				String description = res.getString("description");
				String price = res.getString("price");
				String rating = res.getString("rating");
				int restaurantid = res.getInt("restaurantid");
				String imagepath = res.getString("imagepath");
				 menu1 = new menu(menuid, restaurantid, itemname, description, price, rating, imagepath);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return menu1;
	}

}
