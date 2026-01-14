package chapter06;

public class AF_StudentInfoMain {

	public static void main(String[] args) {
		//오버로드 생성자
		AF_StudentInfo06 studentkim = new AF_StudentInfo06(1018,"김나물",6, "송파구 가락2동");
		
		//출력
		System.out.println(studentkim.studentID);
		System.out.println(studentkim.grade);
		System.out.println(studentkim.address);
		
		System.out.println(studentkim.getStudentName());
		
		//기본생성자
		AF_StudentInfo06 studentkim1 = new AF_StudentInfo06();
		studentkim1.setStudentName("김나경");
		studentkim1.setAddress("송파구 가락동");
		System.out.println(studentkim1.getStudentName());
		System.out.println(studentkim1.getAddress());
		
	}

}
