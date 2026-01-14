package chapter06;

public class AH_StdInfo {

	public String studentName;
	public int grade;
	public int money;
	
	public AH_StdInfo() {
		// TODO Auto-generated constructor stub
	}

	public AH_StdInfo(String studentName, int money) {
		super();
		this.studentName = studentName;
		this.grade = grade;
		this.money = money;
	}
	
	//버스
	public void takeBus(AH_Bus bus) {
		bus.take(1400); //버스회사 수입
		this.money -= 1400; //학생 지출
		
	}
	//지하철
	public void takeSubway(AH_Subway subway) {
		subway.take(1800); //지하철회사 수입
		this.money -= 1800; //학생 지출
		
	}
	public void takeoutBus(AH_Bus bus) {
		bus.takeout(); //지하철회사 수입		
	}
	public void takeoutSubway(AH_Subway subway) {
		subway.takeout(); //지하철회사 수입		
	}
	//잔액 출력
	public void showMoney(AH_StdInfo std) {
		System.out.println(this.studentName+"님의 잔액: "+money+"원");
	}
}
