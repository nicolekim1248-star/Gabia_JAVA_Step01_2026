package chapter06;

public class BC_Example_ProtuctMain {

	public static void main(String[] args) {
		// 1. 기본 생성자
		BC_Product p1 = new BC_Product();
		p1.name = "마우스";
		p1.price = 20000;
		p1.discountRate = 0.05f;
		p1.showInfo();
		p1.getDiscountPrice();

		System.out.println("--------------------------------");

		// 2. 상품명 + 가격 생성자
		BC_Product p2 = new BC_Product("키보드", 50000);
		p2.showInfo();
		p2.getDiscountPrice();

		System.out.println("--------------------------------");

		// 3. 모든 값 생성자
		BC_Product p3 = new BC_Product("노트북", 1000000, 0.2f);
		p3.showInfo();
		p3.getDiscountPrice();

	}

}
