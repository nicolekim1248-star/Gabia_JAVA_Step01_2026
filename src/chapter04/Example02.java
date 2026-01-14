package chapter04;

public class Example02 {

	public static void main(String[] args) {
		// 배열에서 최댓값을 찾아서 출력

		int max = 0;
		int array[] = { 1, 6, 9, 2, 35, 178, 234, 4, 5, 11 };

		for(int i=0; i<array.length;i++) {
			if(max<array[i]) {
				max=array[i];
			}

		}System.out.println("최댓값: "+max);

		System.out.println();
		
		for(int num: array) {
			if(max<num) {
				max=num;
			}
		}System.out.println("최댓값: "+max);



	}

}
