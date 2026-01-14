package chapter04;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {
		// 학생수을 입력받아, 점수를 입력하고 점수리스트를 출력하고 총점과 평균을 분석하는 프로젝트
		
		boolean run =true;
		
		int studentNum=0;
		int[] score = null;//score=new int[studentNum]
		Scanner scan = new Scanner(System.in);

		while(run) {
			System.out.println("-----------------------------------------------");
			System.out.println("1.학생수 | 2.점수입력 | 3.점수리스트 | 4.분석 | 5.종료");
			System.out.println("-----------------------------------------------");
			System.out.print("선택> ");
			
			int selectNo=Integer.parseInt(scan.nextLine());
			
			if(selectNo==1) {
				System.out.print("학생수 입력> ");
				studentNum=Integer.parseInt(scan.nextLine());
				score=new int[studentNum]; //배열의 첨자 정의=메모리 확보
				
			}else if(selectNo==2) {
				for(int i=0; i<score.length; i++) {
					System.out.print((i+1)+"번째 학생 점수 입력> ");
					score[i]=Integer.parseInt(scan.nextLine()); //score 배열방에 요소 추가
				}
				
			}else if(selectNo==3) {
				System.out.println("---점수 출력---");
				for(int i=0; i<score.length; i++) {
					System.out.println((i+1)+"번째 학생 점수: "+score[i]+"점");
				}
			}else if(selectNo==4) {
				int max=0;
				int sum=0;
				double avg=0.0;

				for(int i=0; i<score.length;i++) {
					max = max < score[i] ? score[i] : max;
					sum+=score[i];
					
				}
				avg = sum/(double)(studentNum);
				System.out.println("최고 점수: "+max);
				System.out.println("점수 합계: "+sum);
				System.out.println("점수 평균: "+avg);
				
			}else if(selectNo==5) {
				run=false;
				
			}else {
				System.out.println("재입력 하세요!");
			}
		}
		System.out.println("시스템 종료!");

	}

}
