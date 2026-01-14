package chapter06;

public class AH_Subway {

	//필드
	public String lineNumber;
	int passengerCount;
	int money;

	public void AH_Subway() {
		// TODO Auto-generated method stub

	}
	
	//생성자 오버로딩
	public AH_Subway(String lineNumber) {
		super();
		this.lineNumber = lineNumber;
	}

	
	//메서드
	public void take(int money) { //승객이 낸돈
		this.money+=money; //지하철의 수입
		passengerCount++; //승객 수 증가
	}
	
	public void takeout() { //승객이 낸돈
		 //지하철의 수입
		passengerCount--; //승객 수 증가
	}
	
	public void showInfo() {
		System.out.println("지하철 "+lineNumber + "호선의 승객은 " + passengerCount + "명이고, 수입은 " + money + "원 입니다.");
	}
	
	
	
	
}
