package chapter03.whileTest;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, count, temperature, size;
		String menu;
		int totalPrice1=0, totalPrice2=0;;
		int price =0;
		String temStr = "";
		String sizeStr= "";
		int dprice =0;
		String emo="";
		
		while(run) {
			
			System.out.println("☕스마트 카페 주문☕");
			System.out.println("1. 커피주문 | 2. 디저트 주문 |3. 영수증 출력 |4. 종료");
			System.out.println("----------------------------------------------");
			System.out.println("선택>> ");

			choice = Integer.parseInt(scan.nextLine());
			if(choice==1) {
				System.out.print("주문 수량: ");
				count = Integer.parseInt(scan.nextLine());

				System.out.print("온도 선택 (1.HOT | 2.ICE): ");
				temperature= Integer.parseInt(scan.nextLine());

				System.out.print("사이즈 선택 (1.Regular | 2.Large): ");
				size = Integer.parseInt(scan.nextLine());

				System.out.println("\n -----커피 주문 내역-----");
				

				if(temperature==1) {
					temStr="HOT";
					price = 5000;
				}else if (temperature == 2) {
					temStr="ICE";
					price = 5500;
				}else {
					System.out.println("잘못입력 ");
					continue;
				}

				if(size==1) {
					sizeStr="Regular";
					price += 0;
				}else if (size == 2) {
					sizeStr="Large";
					price += 500;
				}else {
					System.out.println("잘못입력 ");
					continue;
				}

				for(int i=1; i<=count;i++) {
					System.out.println(i+". "+temStr+"아메리카노("+sizeStr+") - "+price);

				}
				totalPrice1 = price * count;
				System.out.println("총 금액: "+totalPrice1+"원");

			}else if(choice==2) {
				System.out.print("주문 수량: ");
				count = Integer.parseInt(scan.nextLine());

				System.out.print("디저트 종류 (케익|쿠키|마카롱): ");
				menu= scan.nextLine();


				System.out.println("\n -----디저트 주문 내역-----");

				

				if(menu.equals("케익")) {
					dprice = 6000;
					emo="🍰";
				}else if (menu.equals("쿠키")) {
					dprice = 3000;
					emo="🍪";
				}else if(menu.equals("마카롱")){
					dprice = 4000;
					emo="🧁";
				}else {
					System.out.println("잘못입력 ");
					continue;
				}

				totalPrice2 = dprice * count;

				for(int i=1; i<=count;i++) {
					System.out.println(i+". "+emo+" "+menu+" - "+dprice);

				}
				if(count>=3) {
					int discount = (int)(totalPrice2 * 0.1);
					System.out.println(" 3개 이상 구매 할인 -" + discount+"원");
					totalPrice2 -= discount;
				}
				
				System.out.println("총 금액: "+totalPrice2+"원");


			}else if(choice==3) {
				System.out.println("\n╔═══════════════════════════════════════╗");
				System.out.println("║            📜 영 수 증 📜              ║");
				System.out.println("╠═══════════════════════════════════════╣");
				System.out.println("║커피 총 금액: "+totalPrice1+"                       ║");
				System.out.println("║디저트 총 금액: "+totalPrice2+"                       ║");
				System.out.println("║총 결제 금액: "+(totalPrice1+totalPrice2+"                       ║"));
				System.out.println("║                                      ║");
				System.out.println("║                                      ║");
				System.out.println("║                                      ║");
				System.out.println("║  스마트 카페에서 구매해주셔서                ║");
				System.out.println("║  감사합니다!                            ║");
				System.out.println("╚═══════════════════════════════════════╝\n");
				
				System.out.println("커피 총 금액: "+totalPrice1);
				System.out.println("디저트 총 금액: "+totalPrice2);
				System.out.println("총 결제 금액: "+(totalPrice1+totalPrice2));
				
				
			}else if (choice==4) {
				
				run=false;
				
			}else {
				System.out.println("다시 입력 하세요.");
			}System.out.println("주문완료!");










		}
	}
}
	
	