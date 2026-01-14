package chapter05;

import java.util.Scanner;

public class Functest06 {

	public static String Edustep(int edu) {
		
		String step="";
		
		switch (edu) {
		case 1: {
			step="초급";
			break;
		}case 2:{
			step="중급";
			break;
		}case 3:{
			step="고급";
			break;
		}
		default:
			System.out.println("잘못 입력");
			step="0";
		}
		return step;
	}
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
        System.out.print("스터디 단계 입력: ");
        int number = scan.nextInt();
        
		String step=Edustep(number);
		System.out.println("현재 수업 단계는 "+step+" 단계입니다.");
		
	}

}
