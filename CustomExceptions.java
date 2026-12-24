package day_7;

class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String message){
		super(message);
	}
}

public class CustomExceptions {
	static void Withdraw(int balance,int amount) throws InsufficientBalanceException {
		if(amount>balance) {
			throw new InsufficientBalanceException("insufficient amount to withdraw");
		}
		System.out.println("Withdraw Successful");
	}
	public static void main(String[] args) {
		int balance=10000;
		try {
			Withdraw(balance,100000);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
