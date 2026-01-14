package chapter05;

public class Functest04 {
	
	//void 생략시 return으로 값을 반환
	public int channelUp(int volume) {
		System.out.println("현재 소리는 "+volume+"입니다. ");

		
		return volume+10; //호출한 곳으로 반환
	}
	// 반환값이 없음
	public void channelDown(int volume) {
		System.out.println("소리를 "+volume+"만큼 내립니다. ");
	}
//-----------------------------------------------------------------------
	
	public static void main(String[] args) {
		
		Functest04 tv=new Functest04();
		
		int volume = 5;
		int v=tv.channelUp(volume);
		System.out.println("소리를 "+v+"로 올립니다.");
		System.out.println("--------------------------------");
		System.out.println("소리를 "+tv.channelUp(volume)+"로 올립니다.");
		System.out.println("--------------------------------");
		tv.channelDown(volume);
		
		
		
	}

}
