
public class test05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i = 10;
		
		int j = 11;
		
		boolean flag = false;
		
		if(i >= j && i <= j) {
			flag = true;
		}
		
		if( flag ) {
			flag = false;
			if(i >= j || i <= j) {
				flag = true;
			}
		}
		
		System.out.println(flag);
		

	}

}
