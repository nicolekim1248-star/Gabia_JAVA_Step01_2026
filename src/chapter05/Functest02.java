package chapter05;

import javax.swing.JOptionPane;

public class Functest02 {
	
	//메서드
	//int num1,int num2 ==> 매개변수
	public static void sum(int num1,int num2) {
		int sum=num1+num2;
		System.out.println("두수의 합 "+sum);
	}

	//------------------------------------------------------
	
	public static void main(String[] args) {
		int a,b;
		a=Integer.parseInt(JOptionPane.showInputDialog("값1"));
		b=Integer.parseInt(JOptionPane.showInputDialog("값2"));
		
		

		Functest02 obj=new Functest02();
		
		obj.sum(a, b);
		
		
	}

}
