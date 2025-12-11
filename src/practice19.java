
public class practice19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 *  1. 1 ~ 10 까지의 숫자가 저장된 배열을 새 배열에 복사하시오.
		 * 
		 *  2. 1번 문제에서 만든 새 배열의 값을
		 * 
		 * */
		
		int[] arr = {1,2,3,4,5,6,7,8,9,10};
		int[] arr2 = new int[arr.length];
		for(int i = 0; i < arr.length; i++) {
			arr2[i] = arr[i];
		}
		
		System.out.println(arr[8]);
		
		
		for(int i = 0; i < arr2.length -1; i++) {
			for(int j = 0; j < arr2.length - 1 - i; j++) {
				if(arr2[j] < arr2[j + 1]) {
					int temp = arr2[j];
					arr2[j] = arr2[j + 1];
					arr2[j + 1] = temp;
				}
			}
			
			System.out.print(arr2[i] + " ");
			
		}
		
		
		
		

	}

}
