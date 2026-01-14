package chapter06;

public class AH_Bus {

	//필드
	int busNumber;
	int passengerCount;
	int money;
	
	public AH_Bus() {
		// TODO Auto-generated constructor stub
	}

	//생성자 오버로딩
	public AH_Bus(int busNumber) {
		super();
		this.busNumber = busNumber;
	}

	
	//메서드
	public void take(int money) { //승객이 낸돈
		this.money+=money; //버스의 수입
		passengerCount++; //승객 수 증가
	}
	public void takeout() { //승객이 낸돈
		 //지하철의 수입
		passengerCount--; //승객 수 증가
	}
	
	public void showInfo() {
		System.out.println(busNumber + "번 버스의 승객은 " + passengerCount + "명이고, 수입은 " + money + "원 입니다.");
	}
	
	
	
	
}
