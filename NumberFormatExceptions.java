package day_7;

public class NumberFormatExceptions {
	public static void main(String[] args) {
		String name="Kumar";
		try {
			int number=Integer.parseInt(name);
			System.out.println(number);
		}
		catch(NumberFormatException e) {
			System.out.println("Invalid conversion");
			System.out.println(e.getMessage());
		}
	}
}
