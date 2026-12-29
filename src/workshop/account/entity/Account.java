package workshop.account.entity;

import workshop.account.exception.InsufficientBalanceException;

public class Account extends Object {
	private String custId;
	private String acctId;
	private int balance;

	public Account() {
		System.out.println(this.getClass().getName() + "기본생성자 호출");
	}

	// 생성자 오버로딩
	public Account(String custId, String acctId, int balance) {
		super();
		this.custId = custId;
		this.acctId = acctId;
		this.balance = balance;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getAcctId() {
		return acctId;
	}

	public void setAcctId(String acctId) {
		this.acctId = acctId;
	}

	public int getBalance() {
		return balance;
	}

	public void deposit(int amount) {
		this.balance += amount;
	}

	public void withdraw(int amount) throws InsufficientBalanceException {
		if (amount > this.balance) {
			throw new InsufficientBalanceException("잔액이 부족합니다. 현재 잔액은: ", this.balance);
		}
		this.balance -= amount;
	}

	// 컴파일 타임에 오버라이딩 관련 오류를 확인할 수 있게 해주는 어노테이션
	@Override
	public String toString() {
		return "Account [custId=" + custId + ", acctId=" + acctId + ", balance=" + balance + "]";
	}
}
