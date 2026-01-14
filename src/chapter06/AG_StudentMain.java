package chapter06;

public class AG_StudentMain {

	public static void main(String[] args) {
		
		//기본생성자를 이용한 student1 객체 생성
		AG_Student07 student1 = new AG_Student07(); //기본 생성자가 있어야만 빈칸있는 객체 생성 가능
		
		//1. 이름 주소를 입력하고 출력(showStudentInfo)
		student1.setStudentName("나경");
		student1.setAddress("송파");
		student1.showStudentInfo();
		
		System.out.println("----------------------------");
		//2. 생성자를 이용한 이름 주소 초기화 student2	
		AG_Student07 student2 = new AG_Student07("나물","가락동");

		//2-1.출력(showStudentInfo)
		student2.showStudentInfo();
		
		System.out.println("----------------------------");
		//3. getter/setter를 이용한 초기화 student3
		AG_Student07 student3 = new AG_Student07(); //
		student3.setStudentName("나림");
		student3.setAddress("서울");
		
		//3-1. 출력(showStudentInfo)
		student3.showStudentInfo();
		//3-2. 출력(getStudentName/getAddress)
		System.out.println(student3.getStudentName()+", "+student3.getAddress());
	}

}
