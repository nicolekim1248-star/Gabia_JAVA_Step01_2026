package chapter06;

public class AC_MyDateMain {

	public static void main(String[] args) {
		
		AC_MyDate03 date = new AC_MyDate03();
		date.year=2025;
		date.month=12;
		date.day=30;
		
		System.out.println(date.year+". "+date.month+". "+date.day);
	}

}
