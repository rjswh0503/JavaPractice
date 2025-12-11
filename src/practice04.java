
public class practice04 {
	public static void main(String[] args) {
		/*
		 * 
		 *	 버스 요금이 1,400원입니다.	
			친구 3명과 함께 버스를 타려고 하는데, 10,000원이 있습니다.
			4명 모두 탈 수 있는지, 탈 수 있다면 남는 돈은 얼마인지 출력하세요.
		 * 
		 * */
		
		int bus = 1400;
		int myMoney = 10000;
		
		
		
		
		int sum  = 0;
		
		for(int i = 0; i <= 4; i++) {
			sum = bus * i;
			
			if(bus > myMoney) {
				System.out.printf("현재 가지고 있는 금액으로는%d명에서 못탑니다.", i);
			} else {
				sum = sum - myMoney;
				System.out.printf("%d 탑승 완료, 남은 금액: %d", i,sum);
			}
			
		
			
		}
		
		System.out.println("총 금액 : " + sum + "원");
		
		
	}
}
