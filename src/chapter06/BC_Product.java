package chapter06;

public class BC_Product {

	String name;
	int price;
	float discountRate;
	
	public BC_Product() {
		
	}

	public BC_Product(String name, int price) {
		super();
		this.name = name;
		this.price = price;
		
	}

	public BC_Product(String name, int price, float discountRate) {
		super();
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}
	
	
	
	public void getDiscountPrice() {
		System.out.println("최종가격: "+(int)(price - (price*discountRate)));
	}

	public void showInfo() {
		System.out.println("상품명: "+name+ 
							" | 원가: "+price+
							" | 할인율: "+discountRate);
	}
	
}
