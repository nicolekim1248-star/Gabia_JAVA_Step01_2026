package chapter03.whileTest;

public class While01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		while(true) {
			int num=(int)(Math.random()*6)+1; //1,2,3,4,5,6
			System.out.println("주사위의 눈: "+num);
			
			if(num==6) {
				break;	
			}//if
			
		}//w
		System.out.println("프로그램 종료");
	}//m

}//c
