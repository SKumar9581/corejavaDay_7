package day_7;

class InvalidAgeException extends RuntimeException{
	InvalidAgeException(String message){
		super(message);
	}
}

public class RuntimeExceptions {
	static void checkAge(int a) throws InvalidAgeException
	{
		if(a<18) {
			throw new InvalidAgeException("Age must be 18 or above");
		}
		System.out.println("Eligible to vote");
	}
	public static void main(String[] args) {
		try {
			checkAge('a');
		}
		catch(RuntimeException e) {
			System.out.println(e.getMessage());
			System.out.println(e.toString());

		}
	}

}
