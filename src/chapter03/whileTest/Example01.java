package chapter03.whileTest;

import java.util.Scanner;

public class Example01 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("메세지를 입력하시오.");
		System.out.println("종료하려면 no를 입력하시오: ");
		
		String input;
		
		
		do {
			
			input=sc.nextLine();
			System.out.println(input);
			
		}while(!input.equals("no"));
		System.out.println();
		System.out.println("종료!");
		
		
		
		
		
		
		
		
		
		
		
	}//m

}//v
