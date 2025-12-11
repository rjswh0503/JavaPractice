import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class practice22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		 * 
		 * for (i는 0부터 5까지) { while (계속 반복) { 숫자를 랜덤으로 뽑는다
		 * 
		 * 중복있어 = false
		 * 
		 * for (j는 0부터 i 앞까지) { 만약 (배열[j] == 뽑은숫자) { 중복있어 = true } }
		 * 
		 * 만약 (중복없으면) { 배열[i] = 뽑은숫자 빠져나가기 } } }
		 * 
		 * 
		 * 
		 * 
		 * 
		 */

		int[] guestArr = new int[6];
		int[] lotto = new int[6]; // ← 여기로 이동!
		Scanner sc = new Scanner(System.in);

		// 1단계: 사용자 입력 받기 (중복 체크 포함)
		for (int i = 0; i < 6; i++) {
			while (true) {
				System.out.println((i + 1) + "번째 숫자를 입력하세요 (1~46):");
				 guestArr[i] = sc.nextInt();

				// 범위 체크
				if (guestArr[i] > 46 || guestArr[i] < 1) {
					System.out.println("❌ 숫자는 1부터 46까지 입력해주세요.");
					continue; // 다시 입력
				}

				// 중복 체크
				boolean isDuplicate = false;
				for (int j = 0; j < i; j++) {
					if (guestArr[j] == guestArr[i]) {
						isDuplicate = true;
						break;
					}
				}

				if (isDuplicate) {
					System.out.println("❌ 이미 입력한 숫자입니다!");
					continue; // 다시 입력
				}

				// 통과!
				guestArr[i] = guestArr[i];
				System.out.println("✅ 입력 완료!");
				break;
			}
		}

		// 2단계: 로또 번호 랜덤 생성 (중복 없이)
		Random rand = new Random();
		for (int i = 0; i < 6; i++) {
			while (true) {
				int num = rand.nextInt(46) + 1;

				boolean isDuplicate = false;
				for (int j = 0; j < i; j++) {
					if (lotto[j] == num) {
						isDuplicate = true;
						break;
					}
				}

				if (!isDuplicate) {
					lotto[i] = num;
					break;
				}
			}
		}

		// 3단계: 맞은 개수 확인
		int atari = 0;
		for (int g = 0; g < 6; g++) {
			for (int i = 0; i < 6; i++) {
				if (guestArr[g] == lotto[i]) {
					atari++;
					break;
				}
			}
		}

		System.out.println("\n========== 결과 ==========");
		System.out.println("내 번호:   " + Arrays.toString(guestArr));
		System.out.println("로또 번호: " + Arrays.toString(lotto));
		System.out.println("맞은 개수: " + atari + "개");

	}

}
