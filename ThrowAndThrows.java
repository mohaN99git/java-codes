package Exceptionhandling;

class limitExceedsException extends RuntimeException{
	 public limitExceedsException(String s) {
		 super(s);
	 }
}
class insufficientBalanceException extends RuntimeException{
	public insufficientBalanceException(String s) {
		super(s);
	}
}
class Withdrawal{
	String name;
	int limit;
	int balance;
	Withdrawal(String name,int balance,int limit){
		this.name=name;
		this.balance=balance;
		this.limit=limit;
	}
	void withdraw(int amount) 
	{
		if(amount>limit && amount<balance) {
			throw new limitExceedsException("withdraw amount exceeds the limit");
		}
		else if(amount>balance) {
			throw new insufficientBalanceException("sorry,insufficient balance");
		}
		else {
			balance-=amount;
			System.out.println("balance:"+balance);
		}
	}
}
public class ThrowAndThrows {
public static void main(String[] args) {
	Withdrawal w=new Withdrawal("mohan",60000, 40000);
	try {
	w.withdraw(70000);
	}
	catch(limitExceedsException e) {
		System.out.println(e.getMessage());
	}
	catch(insufficientBalanceException e) {
		System.out.println(e.getMessage());
	}
}
}
