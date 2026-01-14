package chapter06;

public class AD_CarMain {

	public static void main(String[] args) {

		AD_Car04 myCar = new AD_Car04();
		
		System.out.println("제작회사: "+ myCar.company);
		System.out.println("모델명: "+ myCar.model);
		System.out.println("색상: "+ myCar.color);
		System.out.println("최고 속도: "+ myCar.maxSpeed);
		System.out.println("현재 속도: "+ myCar.speed);
		
		myCar.speed=80;
		System.out.println("현재 속도: "+ myCar.speed);
		
	}

}
