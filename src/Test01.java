
import java.util.Scanner;

public class Test01 {
	public static void main(String[] args) {

//		[202512021146]
		String name = "신재헌";
		System.out.print(name);
		System.out.print(" *");
		System.out.println(" 입니다.");

		Scanner sc = new Scanner(System.in);

		System.out.print("숫자를 입력하세요:");
		int num = sc.nextInt();
		System.out.print("연산자: ");
		String op = sc.next();
		
		
		System.out.print("숫자를 입력하세요");
		int num1 = sc.nextInt();
		
		int result = 0;

		switch (op) {
		
		case "+" : 
			result = num + num1;
			break;
		case "-" :
			result = num - num1;
			break;
		case "*" : 
			result = num * num1;
			break;
		case "/" :
			result = num / num1;
			break;
		case "%" :
			result = num % num1;
			break;
		}
		
		System.out.println("결과: " + result);
		
		
		
	}
}
