package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dto.Order;
import util.DBConnection;

public class OrderDao {
	
	String sqlQuery="insert into forders values(?,?,?,?)";
	public boolean placeOrder(Order order) {
		
		try (Connection con =DBConnection.connect();
			PreparedStatement	ps=con.prepareStatement(sqlQuery)){
			ps.setInt(1,order.getOrderId());
			ps.setInt(2, order.getFoodId());
			ps.setInt(3, order.getQuantity());
			ps.setDouble(4, order.getTotalPrice());
			return ps.executeUpdate()>0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;	
	}
    public void viewAllOrders() {

        String sql = """
                SELECT
                    o.order_id,
                    f.foodname,
                    f.price,
                    o.quantity,
                    o.total_price
                FROM forders o
                JOIN food f
                ON o.fid = f.fid
                ORDER BY o.order_id
                """;

        try (
                Connection connection = DBConnection.connect();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery();
        ) {

            System.out.println();
            System.out.println("---------------------------------------------------------------");
            System.out.printf("%-10s %-15s %-10s %-10s %-10s%n",
                    "Order ID", "Food", "Price", "Qty", "Total");
            System.out.println("---------------------------------------------------------------");

            while (resultSet.next()) {

                System.out.printf("%-10d %-15s %-10.2f %-10d %-10.2f%n",
                        resultSet.getInt("order_id"),
                        resultSet.getString("food_name"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("quantity"),
                        resultSet.getDouble("total_price"));
            }

            System.out.println("---------------------------------------------------------------");

        } catch (Exception exception) {

            exception.printStackTrace();
        }
    }
}


