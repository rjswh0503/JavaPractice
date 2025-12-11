
public class Practice03 {
	public static void main(String[] args) {
		/*
		 *  실습
		 *  1. 커피 한 잔당 가격은 3500원이다. 손님이 백만원으로 커피를 주문하는 상황을 반복문으로 출력하시오.
		 *  
		 *  예)커피번호 2 - 누적금액 (7000원)
		 * 
		 * 
		 *  if문 + for문 
		 * 
		 * 
		 * 
		 *  2. 1번 문제에서 주문 10잔당 무료 1잔이 서비스 되도록 구현하시오.
		 * 		예)커피번호 11 - 서비스
		 * */
		
		
		
		int price = 3500;
		int money = 1000000;
		int  result = money / price;
		int sum = 0;
		
		for(int i = 1; i <= result; i ++) {
			
				if(i % 11 == 0) {
					System.out.printf("10잔당 1잔 서비스 입니다. \n 누적금액:%d  \n", sum);
			} else {
				sum = sum + price;
				System.out.printf("커피번호- %d \n 누적금액: (%d원) \n", i, sum);
			}
				
			
		}
			
		
	}
}
