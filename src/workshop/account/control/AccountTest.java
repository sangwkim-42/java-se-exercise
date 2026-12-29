package workshop.account.control;

import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		System.out.println("객체생성");
		
		try {
			Account account = new Account();
			
			account.setCustId("A1100");
			account.setAcctId("221-22-3477");
			account.deposit(100000);
			account.withdraw(1000);
			
			System.out.println("고객번호: " + account.getCustId());
			System.out.println("계좌번호: " + account.getAcctId());
			System.out.println("잔액: " + account.getBalance());
			System.out.println("--------------------------------------");
			
			
			Account account2 = new Account("A2100", "221-22-4577", 10000);
			System.out.println("고객번호: " + account2.getCustId());
			System.out.println("계좌번호: " + account2.getAcctId());
			System.out.println("잔액: " + account2.getBalance());
			
			// println은 객체를 전달받으면 toString을 호출하므로
			// Object.toString을 오버라이딩 하면 원하는 형식으로 출력 가능
			account2.withdraw(20000);
			System.out.println(account2);
		} catch (InsufficientBalanceException e) {
			System.err.println("Error 메시지: " + e.getMessage() + e.getCurrentBalance());
		}
	}
}
