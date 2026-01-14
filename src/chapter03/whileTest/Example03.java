package chapter03.whileTest;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		
		boolean run=true;
		int balance =0;
		
		Scanner sc =new Scanner(System.in);
		
		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			String number=sc.nextLine();
			
			switch(Integer.parseInt(number)) {
			case 1: {
				System.out.print("예금액> ");
				String money=sc.nextLine();
				balance+= Integer.parseInt(money);
				break;
				
			}case 2:{
				System.out.print("출금액> ");
				String money=sc.nextLine();
				balance -= Integer.parseInt(money);
				break;
				
			}case 3:{
				System.out.print("잔고> "+balance);
				System.out.println();
				break;
				
				
			}default:{
				System.out.println("시스템 종료!");
				run=false;
			}
			}
		}//nextLine()로 받으면 엔터로 발생되는 줄을 무시
		// nextInt()로 받으면 정수만 변수에 입력되고 엔터를 입력하는 순간 한줄이 버퍼에 담김
		//이후에 nextLine()사용 시 버퍼의 한줄을 가져옴 >> 에러 발생
	}

}
