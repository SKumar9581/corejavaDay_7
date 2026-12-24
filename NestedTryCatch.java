package day_7;

public class NestedTryCatch {
	public static void main(String[] args) {
		try {
			System.out.println("Outer try");
			try {
				int a=10/0;
				System.out.println(a);
			}
			catch(ArithmeticException e) {
				System.out.println(e.getMessage());
			}
			int [] arr= {10,20,30};
			System.out.println(arr[5]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}
}
