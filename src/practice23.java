import java.util.Arrays;
import java.util.Scanner;

public class practice23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		int[] password = new int[4];

		for (int i = 0; i < password.length; i++) {
			while (true) {
				System.out.println("숫자를 입력하세요.[0 ~ 9]");
				password[i] = sc.nextInt();
				if (password[i] > 9 || password[i] < 1) {
					System.out.println("숫자는 [0 ~ 9] 사이로 입력해주세요.");
					continue;
				}
				
				if( i > 0 && password[ i - 1] == password[i]) {
					System.out.println("중복된 숫자가 있습니다. 다시 해주세요.");
					continue;
				}
				 
				break;
			}

		}

		System.out.println("현재의 패스워드 :" + Arrays.toString(password));

	}

}
