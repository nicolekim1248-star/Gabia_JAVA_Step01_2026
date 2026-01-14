package chapter06;

public class AG_Student07 {
	
	/*
	 *캡슐화: 클래스를 만드는 과정, 클래스를 모아 패키지로 묶음 같은 과정 
	 *클래스를 쓰는이유: 유사한것들을 필요할때 꺼내쓰기 위해
	 *
	 */
	
	
	//필드 (필요한 모든 변수를 선언 하는 곳) 
	
	//final = 상수값(변하지 않는 값) EX)주민번호,생일
	public static final int studentID=1000;
	public String studentName;
	int grade;
	String address;
	
	
	//기본 생성자
	public AG_Student07() {
		
	}
	
	
	//오버로딩 생성자(String studentName / String address)
	public AG_Student07(String studentName, String address) {
		super();
		this.studentName = studentName;
		this.address = address;
	}

	// 메서드(getter setter)
	public String getStudentName() {
		return studentName;
	}


	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}


	public int getGrade() {
		return grade;
	}


	public void setGrade(int grade) {
		this.grade = grade;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public static int getStudentid() {
		return studentID;
	}
	
	public void showStudentInfo() {
		System.out.println(studentName + ", " + address );
	}
	
	
	
}
