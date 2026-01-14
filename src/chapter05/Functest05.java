package chapter05;

import java.util.Scanner;

public class Functest05 {
   
   public static void EduStep(int step) {
      
      if(step ==1) {
         System.out.print("해당하는 스터디 단계는 step1 입니다.");
      }else if(step == 2) {
         System.out.print("해당하는 스터디 단계는 step2 입니다.");
      }else if(step == 3) {
         System.out.print("해당하는 스터디 단계는 step3 입니다.");
      }else {
         System.out.print("해당하는 스터디가 없습니다.");
      }
   }
   //=========================================
   public static void main(String[] args) {
      // TODO Auto-generated method stub
      Scanner scan = new Scanner(System.in);
        System.out.print("스터디 단계 입력: ");
        int number = scan.nextInt();

   
        EduStep(number);
      
   }

}