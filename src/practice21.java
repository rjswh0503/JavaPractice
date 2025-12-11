import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class practice21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] guestArr = new int[6];
		Scanner sc = new Scanner(System.in);

		while (true) {
			for (int i = 0; i < 6; i++) {
				System.out.println("숫자를 입력하시오,");
				guestArr[i] = sc.nextInt();

				if (guestArr[i] > 46 || guestArr[i] < 1) {
					System.out.println("숫자는 1 이상 46미만으로 입력해주세요.!");
					continue;
				}
	
			}
			break;
		}

		int[] lotto = new int[6];
		Random rand = new Random();
		int i = 0;
		for (; i < 6; i++) {
			 lotto[i] = rand.nextInt(45) + 1;
			 
			 boolean Same = false;
				for(int j = 0; j < i; j++) {
					if(lotto[j] == lotto[i]) {
						Same = true;
						break;
					}
				}
				
				
		}
		
		
		
		int atari = 0;
		for (int g = 0; g < 6; g++) {
			for (; i < 6; i++) {
				if (guestArr[g] == lotto[i]) {
					atari++;
					break;
				}
			}
		}
		System.out.println(Arrays.toString(guestArr));
		System.out.println(Arrays.toString(lotto));
		System.out.printf("맞은 갯수 : %d ", atari);
	}

}
