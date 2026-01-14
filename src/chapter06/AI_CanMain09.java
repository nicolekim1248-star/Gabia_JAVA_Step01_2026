package chapter06;

import java.util.Scanner;

public class AI_CanMain09 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int money = 0;
		String choice;
		
		//음료 준비
		AI_Vending ven = new AI_Vending();		
		System.out.print("금액 투입>> ");
		money=Integer.parseInt(scan.nextLine());
		
		ven.init();
		ven.showCans(money);
		System.out.println("-----------------");
		
		System.out.println("음료 선택>> ");
		choice=scan.nextLine();
		
		ven.outCan(choice);
		
		
	}

}
