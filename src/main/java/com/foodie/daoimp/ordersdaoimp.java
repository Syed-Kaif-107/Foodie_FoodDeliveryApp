package com.foodie.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.foodie.DB.dbconnection;
import com.foodie.dao.ordersdao;
import com.foodie.model.orders;

public class ordersdaoimp implements ordersdao
{
	@Override
	public int addorders(orders o) {
		int orderid = 0;
		String sql =  "INSERT INTO orders (userid, restaurantid, address, payment, status, order_date, total_amount) "
			      + "VALUES (?, ?, ?, ?, ?, ?, ?)";
		Connection conn = dbconnection.getconnection();
		try {
			PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			pst.setInt(1, o.getUserid());
			pst.setInt(2, o.getRestaurantid());
			pst.setString(3, o.getAddress());
			pst.setString(4, o.getPayment());
			pst.setString(5, o.getStatus());
			pst.setTimestamp(6, o.getOrder_date());
			pst.setDouble(7, o.getTotal_amount());
			int res = pst.executeUpdate();
			
			
			ResultSet generatedKeys = pst.getGeneratedKeys();
			while(generatedKeys.next())
			{
				orderid=generatedKeys.getInt(1);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderid;
		
	}
	
	
	
	
	
	
	
	
	
	@Override
	public orders getallorder(int orderid) {
		String sql = "select * from orders where orderid = ?";
		orders o = null;
		Connection conn = dbconnection.getconnection();
		try {
			PreparedStatement pst = conn.prepareStatement(sql);
			pst.setInt(1, orderid);
			ResultSet res = pst.executeQuery();
			while(res.next())
			{
				int orderidd = res.getInt("orderid");
				int userid = res.getInt("userid");
				int restaurantid = res.getInt("retaurantid");
				String address= res.getString("address");
				String payment = res.getString("payment");
				String status = res.getString("status");
				Timestamp order_date = res.getTimestamp("order_date");
				double total_amount = res.getDouble("total_amount");
				new orders(orderidd, userid, restaurantid, address, payment, status, order_date, total_amount);
			}
	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return o;
	}
	

	@Override
	public List<orders> getall() {
		String sql = " select * from orders";
		ArrayList<orders> list = new ArrayList<orders>();
		Connection conn = dbconnection.getconnection();
		try {
			PreparedStatement pst = conn.prepareStatement(sql);
			ResultSet res = pst.executeQuery();
			while(res.next())
			{
				orders o = new orders();
				o.setOrderid(res.getInt("orderid"));
				o.setUserid(res.getInt("userid"));
				o.setRestaurantid(res.getInt("restaurantid"));
				o.setAddress(res.getString("address"));
				o.setPayment(res.getString("payment"));
				o.setStatus(res.getString("status"));
				o.setOrder_date(res.getTimestamp("order_date"));
				o.setTotal_amount(res.getDouble("total_amount"));
				list.add(o);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return list;
	}
}
