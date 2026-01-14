package chapter03.whileTest;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {

		boolean run = true;
		int balance =0;
		Scanner sc =new Scanner(System.in);


		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			int number= Integer.parseInt(sc.nextLine());

			if(number==1) {
				System.out.print("예금액> ");
				int money=Integer.parseInt(sc.nextLine());
				if(money<0) {
					System.out.println("잘못 입력");
				}else {
					balance+= money;
				}
			}else if (number==2) {

				System.out.print("출금액> ");
				int money=Integer.parseInt(sc.nextLine());
				if(money>balance) {
					System.out.println("잔액 부족");
				}else {
					balance -= money;
				}

			}else if(number ==3) {
				System.out.print("잔고> "+balance);
				System.out.println();
			}else if(number ==4) {
				System.out.println("시스템 종료!");
				run=false;
			}else {
				System.out.println("잘못 입력하셧습니다. 다시 입력해주세요.");
			}


		}
	}

}
