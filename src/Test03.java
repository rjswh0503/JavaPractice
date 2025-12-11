import java.util.Scanner;

public class Test03 {
	public static void main(String[] args) {
		
		String args1 = args[0];
		System.out.println(args1);
		
		
		Scanner sc = new Scanner(System.in);
		System.out.print("점수를 입력해주세요: ");
		int num = sc.nextInt();
		
		if(num >= 90) {
			System.out.println("점수: " + num + " 학점: A ");
		}else if(num >= 70 && num <= 89) {
			System.out.println("점수: " + num + " 학점: B ");
		}else if(num >= 50 && num <= 69 ) {
			System.out.println("점수: " + num + " 학점: C");
			
		}else if(num >= 30  && num <= 49) {
			System.out.println("점수: " + num + " 학점: D");
			
		}else {
			System.out.println("점수: " + num + " 학점: F");
		}
		
	}

}
