import java.util.Random;
import java.util.Scanner;

public class practice14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		int answer = rand.nextInt(100) + 1;
		System.out.print("숫자를 입력하세요: ");
		int num = sc.nextInt();
		sc.nextLine();

		if (num > answer) {
			System.out.println("더 작은 수를 입력하세요.");
		} else if (num < answer) {
			System.out.println("더 큰 수를 입력하세요.!");
		} else if (num == answer) {
			System.out.println("숫자 맞추기 성공!!");
			System.out.printf("선택한 숫자: %d, 랜덤 숫자:%d", num, answer);
		}
		
		
	}


}
