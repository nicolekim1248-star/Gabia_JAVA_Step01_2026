package chapter05;

public class Example03 {

	
	public static int findMax(int[] arr) {
		
		int max = 0;
		
//		for(int i=0; i<arr.length; i++) {
//			if(max <arr[i]) {
//				max=arr[i];
//			}
//		}
		for(int num:arr) {
			if(max <num) {
				max=num;
			}
		}
		return max;
	}
	
	
	
	
	public static void main(String[] args) {

		int[] numbers = {1,2,3,4,5,6,9,66};
		
		int maxnum = findMax(numbers);
		System.out.println("최댓값: "+maxnum);

	}

}
