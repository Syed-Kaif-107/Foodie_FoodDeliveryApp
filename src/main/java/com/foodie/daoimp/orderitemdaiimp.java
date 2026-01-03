package com.foodie.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.foodie.DB.dbconnection;
import com.foodie.dao.orderitemdao;
import com.foodie.model.orderitems;

public class orderitemdaiimp implements orderitemdao {
	@Override
	public int addorderitems(orderitems o) {
		int orderitemid =0 ;
		String sql = "insert into order_item(orderid,menuid,itemname,quantity,totalprice,menuitems)values(?,?,?,?,?,?)";
		Connection conn = dbconnection.getconnection();
		try {
			PreparedStatement smt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			smt.setInt(1, o.getOrderid());
			smt.setInt(2, o.getMenuid());
			smt.setString(3, o.getItemname());
			smt.setInt(4, o.getQuantity());
			smt.setDouble(5, o.getTotalprice());
			smt.setString(6,o.getMenuitem());
			int executeUpdate = smt.executeUpdate();
			if(executeUpdate==1)
			{
				System.out.println("inserted");
			}else {
				System.out.println("not inserted");
			}
			ResultSet res = smt.getGeneratedKeys();
			while(res.next())
			{
				orderitemid = res.getInt(1);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderitemid;
	}

}
