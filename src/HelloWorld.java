
public class HelloWorld {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// main 메소드는 무조건 있어야 실행이 가능함.

		int a = 13;

		if (a >= 20) {
			System.out.println("성인입니다.");
		} else if (a < 20 && a >= 14) {
			System.out.println("미성년자 입니다.");
		} else if (a >= 5 && a <= 13) {
			System.out.println("아동 입니다.");
		}

	}

}
