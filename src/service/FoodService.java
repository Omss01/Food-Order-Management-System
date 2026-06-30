package service;

import java.util.ArrayList;
import java.util.Scanner;

import dao.FoodDao;
import dao.OrderDao;
import dto.Food;
import dto.Order;

public class FoodService {
	private FoodDao foodDao = new FoodDao();
    private OrderDao orderDao = new OrderDao();
    Scanner sc=new Scanner(System.in);
    public void displayFoods() {
    	ArrayList<Food> foodList=foodDao.getAllFoodItems();
    	System.out.println();
        System.out.println("========== FOOD MENU ==========");
        System.out.printf("%-10s %-20s %-10s%n",
                "Food ID", "Food Name", "Price");
        System.out.println("------------------------------------------");

        for (Food food : foodList) {
            System.out.printf("%-10d %-20s ₹%-10.2f%n",
                    food.getFoodId(),
                    food.getFoodName(),
                    food.getPrice());
        }

        System.out.println("------------------------------------------");
    }
    public void placeOrder() {

        displayFoods();

        System.out.print("\nEnter Order ID : ");
        int orderId = sc.nextInt();

        System.out.print("Enter Food ID : ");
        int foodId = sc.nextInt();

        Food food = foodDao.getFoodItemById(foodId);

        if (food == null) {
            System.out.println("Invalid Food ID.");
            return;
        }

        System.out.println("Food Name : " + food.getFoodName());
        System.out.println("Price     : ₹" + food.getPrice());

        System.out.print("Enter Quantity : ");
        int quantity = sc.nextInt();

        double totalPrice = food.getPrice() * quantity;

        System.out.println("------------------------------");
        System.out.println("Total Price : ₹" + totalPrice);
        System.out.println("------------------------------");

        Order order = new Order();

        order.setOrderId(orderId);
        order.setFoodId(foodId);
        order.setQuantity(quantity);
        order.setTotalPrice(totalPrice);

        boolean status = orderDao.placeOrder(order);

        if (status) {
            System.out.println("Order Placed Successfully.");
        } else {
            System.out.println("Failed to Place Order.");
        }
    }

    // View Orders
    public void viewOrders() {

        orderDao.viewAllOrders();

    }
}


 


