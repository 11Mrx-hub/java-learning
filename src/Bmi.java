import java.util.Scanner;

public class Bmi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入身高（米）:");
        double height = sc.nextDouble();
        System.out.println("请输入体重（公斤）：");
        double weight = sc.nextDouble();
        double bmi = weight / (height * height);
        System.out.println("Bmi="+bmi);
        if (bmi < 18.5) {
            System.out.println("体型偏瘦");
        }else if (bmi >= 18.5 && bmi < 25) {
            System.out.println("正常");
        }else {
            System.out.println("偏胖");
        }

    }
}
