package chapter06;

public class AE_TeamGroup {

	// 멤버변수
	private AE_TeamMember05[] member = new AE_TeamMember05[6];
	private AE_TeamMember05[] member1 = new AE_TeamMember05[6];

	//초기화 메서드
	public void init() {
		
		member[0]=new AE_TeamMember05("김나경", "여");
		member[1]=new AE_TeamMember05("부팀장", "남");
		member[2]=new AE_TeamMember05("팀원1", "여");
		member[3]=new AE_TeamMember05("팀원2", "남");
		member[4]=new AE_TeamMember05("팀원3", "남");
		member[5]=new AE_TeamMember05("팀원4", "여");
		
	}
	public void Disp() {
		for(int i=0; i<member.length;i++) {
			System.out.println("성명 "+member[i].getName());
			System.out.println("성별 "+member[i].getGender());
		}
		
	}
	
}
