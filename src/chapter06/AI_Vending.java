package chapter06;

public class AI_Vending {
	
	//멤버변수
	private AI_Can[] can = new AI_Can[5];
	private int money;

	//생성자

	public AI_Vending() {
		init();
	}
	//메서드
	public void init() {
		can[0] = new AI_Can("환타", 1000);
		can[1] = new AI_Can("사이다", 1200);
		can[2] = new AI_Can("오렌지쥬스", 1100);
		can[3] = new AI_Can("바나나우유", 1400);
		can[4] = new AI_Can("콜라", 1000);
	}
	
	//사용 가능한 음료만 출력하는 메소드
	public void showCans(int m) {
		money=m;
		for(int i=0; i<can.length; i++) {
			if(can[i].getPrice()<=money) {
				System.out.println(can[i].getCanName()+": "+can[i].getPrice());
			}else {
				System.out.println(can[i].getCanName()+": 금액 부족!!");
			}
		}
	}
	
	//선택한 음료만 출력
	public void outCan(String name) {
		for(int i=0; i<can.length; i++) {
			if(name.equals(can[i].getCanName())&&can[i].getPrice()<=money ) {
				System.out.println("선택하신 "+can[i].getCanName()+ "나왔습니다.");
				System.out.println("잔액은 "+(money-can[i].getPrice())+"원");		
			}else if(can[i].getPrice()>money) {
				System.err.println("잔액 부족으로 "+can[i].getCanName()+"출력 불가");
			}
		}
	}
	
}
