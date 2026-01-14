package chapter03.forTest;

public class For06 {

	public static void main(String[] args) {
		// 1에서부터 100까지의 수 중에서 3의 배수를 찾아 합을 계산하세요

		int a;
		int num =0;

		for(a=1;a<=100;a++) {
			if(a%3==0) {
				num+=a;
				System.out.print(a+" ");
				
			}
			
		}
		System.out.println();
		System.out.println("3의 배수 합: "+num);

		int sum=0;
		for (int i=0; i<=100/3; i++) {
			sum+=3*i;
		
		}System.out.println(sum);


	}

}
