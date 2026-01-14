package chapter05;

import java.awt.DisplayMode;

import javax.swing.JOptionPane;

public class Functest03 {


	public static void Display1(String[] A) {

		String res="";

		//A 배열 변수바으이 요소를 모두 res에 저장하는 method
		for(int i=0; i<A.length; i++) {
			res += A[i]+" ";
		}
		System.out.println(res);
		JOptionPane.showMessageDialog(null, "배열의 요소\n"+res);

	}//Display1

	public void Display2(String[] A) {

		String res="";

		//A 배열 변수바으이 요소를 모두 res에 저장하는 method
		for(int i=0; i<A.length; i++) {
			res += A[i]+" ";
		}
		System.out.println(res);
		JOptionPane.showMessageDialog(null, "배열의 요소\n"+res);

	}//Display2

	public static void main(String[] args) {


		String str[] = { "Java", "Oracle", "JSP", "HTML5", "CSS", "SpringBoot" };
		Display1(str);

		System.out.println();

		Functest03 obj = new Functest03();
		obj.Display2(str);
	}

}

//Method Area(Static Area => Metaspace)
//-> static 변수 또는 메서드
//-> 프로그램이 실행시 클래스 로딩되면서 JVM에 적재됨
//-> 객체 생성 없이 사용가능

//Heap 영역(동적 메모리)
//-> new 키워드를 통해 생성됨(객체와 배열)
//-> 인스턴스 변수
//-> close()로 소멸 생략이 가능

// Stack 영역
//-> 지역변수, 메서드 호출, 매개변수
//-> 메서드 호출시 Stack Frame으로 작동
//-> 메서드 종료시 자동 제거
