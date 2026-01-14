package chapter06;

import java.util.Random;

public class AJ_UpDown {

	
	int answer;
	int num;
	int cnt=0;
	
	Random random = new Random();
	
	public AJ_UpDown() {
		answer=random.nextInt(50)+1;
	}
	
	public boolean guess(int num) { //boolean이용: t/f 반환
		cnt++;
		this.num=num;
		if(num<1||num>50){
			System.out.println("1-50 사이의 값을 입력하시오!");
		}else if(num<answer) {
			System.out.println("up");
		}else if(answer<num) {
			System.out.println("down");
		}else if(answer==num) {
			System.out.println("정답");
			System.out.println(cnt+"번 만에 맞춤! 게임 종료!");
			return false;
		}else {
			System.out.println("오류");
		}
		return true;
	}
	
	public String guess1(int num) { //String 이용
		cnt++;
		this.num=num;
		if(num<1||num>50){
			return "1-50 사이의 값을 입력하시오!";
		}else if(num<answer) {
			return "up";
		}else if(answer< num) {
			return "down";
		}else if(answer==num) {
			return "정답";
		}else {
			return "틀림";
		}
		
	}
	
	
}
