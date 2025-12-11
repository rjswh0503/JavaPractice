
public class practice20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 버블정렬
		
		int[] arr = { 5, 2, 8, 10, 9};

		for (int a = 0; a < arr.length; a++) {
			for (int i = 0; i < arr.length - 1; i++) {
				if (arr[i + 1] < arr[i]) {
					int temp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = temp;
				}
			}

		}
		for (int num : arr) {
			System.out.print(num + " ");
		}

	}

}
