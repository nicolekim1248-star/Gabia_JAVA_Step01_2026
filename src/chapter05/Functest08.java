package chapter05;

public class Functest08 {
	
	//Overloading
	
	public void getResult(int n) {
		System.out.println(n+"은(는) int 입니다.");
		
	}
	public void getResult(char n) {
		System.out.println(n+"은(는) char 입니다.");
		
	}
	public void getResult(String n) {
		System.out.println(n+"은(는) String 입니다.");
		
	}
	public void getResult(int n, String str) {
		System.out.println(n+"은(는) int 이고,"+str+"은(는) String 입니다.");
		
	}
}
