import java.math.BigDecimal;

public class test02 {
	
	String name; // 클래스에 있는 변수는 전역변수로서 어느 메소드에서도 사용할 수 있다.)
	
	public static void main(String[] args) {
		
		int global; // 지역변수 (메서드에 있는 변수는 지역변수로서 메서드내에서만 사용이 가능)
		
		// 상수는 고정되는 값이다(수정이 불가능) 그래서 보통 대문자로 작성 하고 _ 까지 넣어주는게 개발자끼리의 약속?
		float PI_VALUE = 3.14f;
		
		
		char grade = 'A';
		
		// int 타입의 범위의 크기를 넘어가버리면 오류가 나기 때문에 뒤에 L을 붙여서 명시적으로 Long타입이라고 해주는 거

		/**
		 * 	숫자 뒤에 L을 붙이면 “이건 long 타입 숫자야 ”라고 자바에게 명확히 알려주는 것이다.
			int 범위를 넘는 큰 숫자를 사용할 때 꼭 필요함.
		 * 
		 * 
		 * */
		long bigNumber = 1231231232213L;
		
		double a = 0.1;
		double b = 0.2;
		
		int result = (int)Math.ceil(a);
		System.out.println(result);
		
		
		BigDecimal a1 = new BigDecimal("0.1");
		BigDecimal a2 = new BigDecimal("0.2");
		
		System.out.println(a2.intValue());
		
		float f1 = 0.1F;
		float f2 = 0.2F;
		System.out.println(f1 + f2);
		
		
		System.out.println(Constants.PI);
		
	
		
		
		
	}
	
	
	public class Constants {
		public static final double PI = 3.14159;
		
		
	}
}
