package chapter04;

public class EnhacedForLoop_10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int numbers[] = {10,20,30,40,50};
		
		for(int k:numbers) {
			System.out.print(k+" ");
		}
		System.out.println();
		System.out.println("---------------------");
		
		
		
		int num[] = { 5, 10, 15, 20, 25 };
		int sum = 0;
		
		for(int i:num) {
			System.out.print(i+" ");
			sum+=i;
			
		}
		System.out.println();
		System.out.println("합계: "+sum);
	}

}
