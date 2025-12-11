import java.util.Arrays;
import java.util.Collections;

public class test21 {
	public static void main(String[] args) {
		
		Integer[] arr = {1,2,3,4,5,6,7,8,9,10};
		
		Arrays.sort(arr, Collections.reverseOrder());
		
		System.out.println(Arrays.toString(arr));
	}
}
