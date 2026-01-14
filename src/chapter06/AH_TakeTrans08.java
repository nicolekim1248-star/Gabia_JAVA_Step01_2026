package chapter06;

public class AH_TakeTrans08 {

	public static void main(String[] args) {

		//학생 2명 생성(studentJames, studentTom)
		AH_StdInfo studentJames = new AH_StdInfo("James", 20000);
		AH_StdInfo studentTom = new AH_StdInfo("Tom", 23000);
		AH_StdInfo studentNK = new AH_StdInfo("NK", 30000);

		//버스 객체
		AH_Bus bus100 = new AH_Bus(100);
		AH_Bus bus999 = new AH_Bus(999);
		
		//studentJames가 100번 버스타기
		studentJames.takeBus(bus100);

		studentJames.showMoney(studentJames);
		bus100.showInfo();

		//studentTom가 999번 버스타기
		studentTom.takeBus(bus999);

		studentTom.showMoney(studentTom);
		bus999.showInfo();
		
		System.out.println("==============================");
		AH_Subway sub2 = new AH_Subway("2");
		AH_Subway sub3 = new AH_Subway("3");
		studentJames.takeSubway(sub2);
		studentTom.takeSubway(sub3);
		studentNK.takeSubway(sub3);
		sub2.showInfo();
		sub3.showInfo();
		studentJames.takeoutSubway(sub3);
		studentJames.showMoney(studentJames);
		studentTom.showMoney(studentTom);
		sub3.showInfo();

		
		
		
		
	}

}
