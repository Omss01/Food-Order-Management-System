package dto;

public class Food {
	private int foodId;
    private String foodName;
    private double price;
    public Food() {
    	
    }
    
	public Food(int foodId, String foodName, double price) {
		this.foodId = foodId;
		this.foodName = foodName;
		this.price = price;
	}
	public int getFoodId() {
		return foodId;
	}
	public void setFoodId(int foodId) {
		this.foodId = foodId;
	}
	public String getFoodName() {
		return foodName;
	}
	public void setFoodName(String foodName) {
		this.foodName = foodName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Food [foodId=" + foodId + ", foodName=" + foodName + ", price=" + price + "]";
	}
	
    
    
    
    
}
