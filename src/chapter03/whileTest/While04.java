package chapter03.whileTest;

import java.util.Scanner;

public class While04 {

	public static void main(String[] args) {
		
		Scanner scan= new Scanner(System.in);
		
		while(true){
			System.out.print("Java 교과목 점수를 입력하세요: ");
			int scr=scan.nextInt();
			
			//if -> 60 이상이면 합격 아니면 불합격
			// 0이하 100초과시 "0~100까지이 점수만 입력 가능합니다.
			if(scr>=60&&scr<=100) {
				System.out.println("합격");
				break;
			}else if(scr<60&&scr>0) {
				System.out.println("불합격");
				break;
			}else {
				System.out.println("0~100까지의 점수만 입력해주세요.");
				
			}
			
			
		}System.out.println("종료");

	}

}
