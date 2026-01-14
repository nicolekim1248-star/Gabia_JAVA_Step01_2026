package chapter03.whileTest;

import java.util.Scanner;

public class Example06 {

	public static void main(String[] args) {
		
		
		int cnt, num;
		boolean run = true;
		String str = ""; 
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("------------------------------------------");
			System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			num=Integer.parseInt(scan.nextLine()); //1. 2. 3
			
			switch(num) {
			case 1:
				System.out.print("빵 개수 입력: ");
				int a=Integer.parseInt(scan.nextLine());
				
				for(cnt=1;cnt<=a;cnt++) {
					System.out.println("빵"+cnt+"개");
				}
				System.out.println("빵 "+a+"개가 완성되었습니다.");
				break;
				
			case 2:
				System.out.print("빵 개수 입력: ");
				int b=Integer.parseInt(scan.nextLine());
				System.out.print("빵 종류 입력: ");
				String c=scan.nextLine();
				for(cnt=1;cnt<=b;cnt++) {
					System.out.println(c+"빵 "+cnt+"개");
				}System.out.println("요청하신"+b+"개의 "+c+"빵이 완성 되었습니다.");
				break;
			case 3: 
				System.out.println("프로그램을 종료합니다.");
				run=false;
				break;
			default:
				System.out.println("잘못 입력했습니다. 다시 입력해주세요.");
			}
				
			
			
			
		}
	}

}
