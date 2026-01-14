package chapter06;

public class AE_TeamMember05 {

	//필드
	public String teamName; //팀명
	public String mName; //팀장
	public String mPhone; //팀장 번호
	public String sName;//부팀자
	public String name; //팀원명
	public String gender; //팀원성별
	
	//생성자- overload 가 있을시 생략 불가
	public AE_TeamMember05() {
		
	}
	//생성자 Overload
	public AE_TeamMember05(String name, String gender) {
		this.name=name;
		this.gender=gender;
		
	}
	public String getTeamName() {
		return teamName;
	}
	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}
	public String getmName() {
		return mName;
	}
	public void setmName(String mName) {
		this.mName = mName;
	}
	public String getmPhone() {
		return mPhone;
	}
	public void setmPhone(String mPhone) {
		this.mPhone = mPhone;
	}
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	
}
