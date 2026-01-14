package chapter03.forTest;

public class For10 {

	public static void main(String[] args) {

		for (int item=1; item <=3; item++) {
			String job = "";
			int gold = 0;
			int total =0;


			if(item ==1) {
				job = "전사";
				gold = 1000;

			}else if(item==2) {
				job="마법사";
				gold=1500;
			}else{
				job="궁수";
				gold=1200;
			}
			System.out.println("=== "+job+" ===");

			for(int count=1; count<=4; count++) {
				int a = gold*count;
				total+=a;
				System.out.println("level "+count+" ->"+(count+1)+": "
						+a+", 누적: "+total+"골드");

			}System.out.println(job+" 총 획득 골드: "+ total);


		
		}System.out.println("모험 끝!!");

	}

}
