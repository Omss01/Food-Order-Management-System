package app;

import java.util.Scanner;

import service.FoodService;

public class FoodOrderApp {
	private static Scanner scanner = new Scanner(System.in);
	private static FoodService foodService = new FoodService();

	public static void main(String[] args) {
		startApplication();
	}

	public static void startApplication() {

		while (true) {

			displayMenu();

			int choice = getChoice();

			processChoice(choice);
		}
	}

	// Display Menu
	public static void displayMenu() {

		System.out.println("\n=====================================");
		System.out.println("   FOOD ORDER MANAGEMENT SYSTEM");
		System.out.println("=====================================");
		System.out.println("1. Display Food Menu");
		System.out.println("2. Place Order");
		System.out.println("3. View All Orders");
		System.out.println("4. Exit");
		System.out.println("=====================================");
	}

	// Read User Choice
	public static int getChoice() {

		System.out.print("Enter Your Choice : ");

		return scanner.nextInt();
	}

	// Process Menu Choice
	public static void processChoice(int choice) {

		switch (choice) {

		case 1:
			foodService.displayFoods();
			break;

		case 2:
			foodService.placeOrder();
			break;

		case 3:
			foodService.viewOrders();
			break;

		case 4:
			exitApplication();
			break;

		default:
			System.out.println("Invalid Choice! Please Try Again.");
		}
	}

	// Exit Application
	public static void exitApplication() {

		System.out.println("Thank You for Using Food Order Management System.");
		scanner.close();
		System.exit(0);
	}
}
