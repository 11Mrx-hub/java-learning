import java.util.Scanner;

public class Grade {
   public  static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("请输入成绩：");
      int score = sc.nextInt();
      if (score >= 90) {
          System.out.println("优秀");
      }else if (score >=60 && score < 90) {
          System.out.println("及格");
      }else {
          System.out.println("不及格");
      }
   }



}
