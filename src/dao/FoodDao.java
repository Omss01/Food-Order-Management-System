package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dto.Food;
import util.DBConnection;
public class FoodDao {
	String sqlQuery1="select * from food";
	String sqlQuery2="select * from food where fid=?";

	public ArrayList<Food> getAllFoodItems(){
		ArrayList<Food> items=new ArrayList<>();
		
		Connection con=DBConnection.connect();
		try {
		PreparedStatement ps=con.prepareStatement(sqlQuery1);
		
		ResultSet rs=ps.executeQuery();
		
		while(rs.next()) {
			Food food=new Food();
			
			food.setFoodId(rs.getInt(1));
			food.setFoodName(rs.getString(2));
			food.setPrice(rs.getInt(3));
			items.add(food);
		}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return items;
	}
	
	public Food getFoodItemById(int foodId) {
		Food food=null;
		Connection	con=DBConnection.connect();
		try {
		PreparedStatement ps=	con.prepareStatement(sqlQuery2);
		ps.setInt(1, foodId);
		ResultSet rs=ps.executeQuery();
		
		if(rs.next()) {
			
			food=new Food();
			
			food.setFoodId(rs.getInt(1));
			food.setFoodName(rs.getString(2));
			food.setPrice(rs.getInt(3));
		}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return food;
		
		
	}
}
