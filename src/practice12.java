import java.util.Scanner;

public class practice12 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("몇 단을 출력하시겠습니까? : ");
		int gu = sc.nextInt();
		 
		
		if(gu > 9 || gu < 2) {
			System.out.println("최소 2단 부터 입니다.");
		}else {
			System.out.println(gu + "단");
				for(int i = 1; i <= 9; i++) {
					System.out.println(gu + " * " + i + " = " + gu * i );
			}
		}
	}
}
