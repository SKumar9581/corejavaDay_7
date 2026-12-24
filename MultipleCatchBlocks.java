package day_7;

public class MultipleCatchBlocks {
	public static void main(String[] args) {
		try {
			int a=10/0;
			System.out.println(a);
			int [] arr= {10,20,30,40};
			System.out.println(arr[5]);
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
