package chapter05;
//총점을 구한 후 평균을 구하여 평균을 리턴
public class Example04 {

	public double calculateAverage(int[] arr) {
		int sum = 0;
//		int cnt = 0;
//		for(int i=0;i<arr.length; i++) {
//			sum+=arr[i];
//			cnt++;
//		}
//		return sum/(double)(cnt);
		
		for(int i:arr) {
			sum+=arr[i];
		}return sum/(double)(arr.length);
	}
	
	
	public static void main(String[] args) {
		Example04 calculator = new Example04();

		int[] numbers = { 5, 10, 15, 20, 25 };
		double average = calculator.calculateAverage(numbers);
		System.out.println("배열의 평균: " + average);

	}

}
