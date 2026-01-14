package chapter03.whileTest;

public class While03 {

	public static void main(String[] args) {

		int i=1;
		int hap=0;
		
		while(i<=100) {
			
			hap+=i;
			i++;
		}System.out.println("1~100까지의 합: "+hap);
		
	}

}
