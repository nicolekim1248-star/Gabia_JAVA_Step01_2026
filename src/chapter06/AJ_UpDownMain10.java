package chapter06;

import java.util.Scanner;
import java.util.Random;

public class AJ_UpDownMain10 {

	public static void main(String[] args) {

		int select;
		boolean check=true;
		String check1;
		// 객체생성
		AJ_UpDown updown = new AJ_UpDown();

		Scanner scan = new Scanner(System.in);
		
		while(check) { //boolean 이용
			System.out.println("1~50사이 숫자 맞춰보세요: ");
			select=Integer.parseInt(scan.nextLine());
			check=updown.guess(select);
			
		}
//		while(true) { //String 이용
//			System.out.println("1~50사이 숫자 맞춰보세요: ");
//			select=Integer.parseInt(scan.nextLine());
//			check1=updown.guess1(select);
//			System.out.println(check1);
//			if(check1.equals("정답")) {
//				break;
//			}
//		}

	}

}
