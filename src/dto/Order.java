package dto;

public class Order {
	private int orderId;
    private int foodId;
    private int quantity;
    private double tprice;
    public Order() {
    	
    }
	public Order(int orderId, int foodId, int quantity,int tprice) {
		this.orderId = orderId;
		this.foodId = foodId;
		this.quantity = quantity;
		this.tprice=tprice;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getFoodId() {
		return foodId;
	}
	public void setFoodId(int foodId) {
		this.foodId = foodId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getTotalPrice() {
		return tprice;
	}
	public void setTotalPrice(double tprice) {
		this.tprice=tprice;
	}	
}
