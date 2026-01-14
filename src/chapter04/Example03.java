package chapter04;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		// 사용자에게 찾고 싶은 숫자를 1에서부터 10까지 입력 받아,
		// 해당 숫자의 인덱스를 찾아 출력하는 프로그램을 만드세요.
		// 단, 사용자가 입력한 값이 배열 인덱스로 나타낼 수 없는 경우 찾을 수 없다는 문구를 출력하세요.

		int[] numbers = { 10, 3, 2, 1, 4, 8, 7, 9, 5, 6 };
		int target; // 알고싶은 숫자
		int index = -100;

		Scanner sc=new Scanner(System.in);
		System.out.println("찾고 싶은 숫자를 1에서 10사이로 입력하시오: ");
		target=sc.nextInt();

		for(int i=0; i<numbers.length;i++) {
			if(target==numbers[i]) {
				target=numbers[i];
				index=i;
				break;
			}
		}
		if(index==-100) {
			System.out.println("인덱스 값을 찾을 수 없음.");
		}else {
			System.out.println("당신이 찾던 숫자는: "+target+", "+"인덱스 번호는: "+index);
		}


	}

}
