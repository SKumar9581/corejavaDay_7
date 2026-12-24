package day_7;

public class NullPointerExceptions {
	public static void main(String[] args) {
		String name=null;
		System.out.println(name);
		try {
			System.out.println(name.length());
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
	}
}
