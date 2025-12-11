import java.util.Scanner;

public class practice02 {

	public static void main(String[] args) {
		
		/*
		 *  실습
		 *  1. 커피 한 잔당 가격은 3500원이다. 손님이 백만원으로 커피를 주문하는 상황을 반복문으로 출력하시오.
		 *  
		 *  예)커피번호 2 - 누적금액 (7000원)
		 * 
		 * 
		 *  if문 + for문 스위치문
		 * 
		 * 
		 * 
		 *  2. 1번 문제에서 주문 10잔당 무료 1잔이 서비스 되도록 구현하시오.
		 * 		예)커피번호 11 - 서비스
		 * */
		
		int myMoney = 1000000;
		
		int coffiePrice = 3500;
		
		int sum = 0;
		
		int i = 1;
		System.out.println("커피 10잔 구매 하시면 1잔 서비스!!");
		for(; i <= 100;  i++) {
			
			sum = coffiePrice * i;
			System.out.println(i + "잔 구매했습니다. 누적금액: - " + sum);
			if(i % 11 == 0) {
				System.out.println(i + "잔 누적으로 1잔 서비스");
			}
			
			
		}
		
		System.out.println("지금까지 총 누적금액 : " + sum);
		
		int result = myMoney - sum;
		System.out.println("---------------------");
		System.out.println("남은 돈 " + result);
	
	}
}
