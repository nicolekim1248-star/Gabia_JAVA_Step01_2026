package chapter06;

public class AE_TeamMain {

	public static void main(String[] args) {


		AE_TeamGroup team = new AE_TeamGroup();
		
		team.init();
		team.Disp();
		
		System.out.println();
		AE_TeamMember05 t = new AE_TeamMember05();
		
		t.setName("김재형");
		System.out.print("팀장이름: "+t.getName());
		t.setmPhone("010-1111-2222");
		System.out.println("전화번호: "+t.getmPhone());

	}

}
