package chapter06;

public class AF_StudentInfo06 {

	//필드
	int studentID;
	private String studentName;
	int grade;
	String address;
	
	//생성자
	public AF_StudentInfo06() {
		
	}
	//생성자 Overloading(studentID, studentName, grade, address)
	public AF_StudentInfo06(int studentID, String studentName, int grade, String address) {
		super();
		this.studentID = studentID;
		this.studentName = studentName;
		this.grade = grade;
		this.address = address;
	}
	public int getStudentID() {
		return studentID;
	}
	public void setStudentID(int studentID) {
		this.studentID = studentID;
	}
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
	
	

}
