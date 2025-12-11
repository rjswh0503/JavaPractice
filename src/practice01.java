import java.util.Scanner;

public class practice01 {
	public static void main(String[] args) {
		
		/**
		 * 
		 *  커피 한잔당 가격은 4500원이다.
		 *  손님은 돈을 100만원 가지고 있다 몇잔을 살 수 있고 잔돈은 얼마일까
		 * 
		 * 
		 *  
		 * 
		 * */
		
		
		
		int coffie = 4500;
		int money = 1000000;
		
		int how = money - coffie;
		
	
		Scanner sc = new Scanner(System.in);
		System.out.print("몇잔을 구매하시겠습니까? : ");
		int jan = sc.nextInt();
				
		int result = money - (coffie * jan)  ;
		
		System.out.printf("총 구매 잔 : %d 남은 돈: %d원", jan, result);
		
		
	
		/**
		 * 
		 *  학생의 일본어 점수가 90점 초과거나 컴퓨터 점수가 90점 이상이면 A학점을 부여하는 논리식을 작성하시오.
		 *  
		 * 
		 * 
		 *  
		 * 
		 * */
		
		
	
		
		
		Scanner sc1 = new Scanner(System.in);
		System.out.println("학생 점수를 작성하시오.");
		System.out.print("일본어: ");
		int japan  = sc1.nextInt();
		System.out.print("컴퓨터: ");
		int compu = sc1.nextInt();


		System.out.printf("일본어 점수 : %d, 컴퓨터 점수 : %d", japan, compu);
		
	
		
		if(japan > 90 && compu >= 90 ) {
			System.out.print("학점 A");
		}else if(japan <= 89 || compu >= 90) {
			System.out.print("학점 B");
		}
		
		
		
		
		
		
		
	}

}
