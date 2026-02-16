package com.capg.service;

import com.capg.beamclass.LpuBank;
import com.capg.beamclass.Transactions;
import com.capg.dao.BankDAO;
import com.capg.dao.TransactionDAO;

public class BankService {
	private static final String List = null;
	LpuBank account = null;
	BankDAO dao = new BankDAO();
	TransactionDAO tdao = new TransactionDAO();
	//service 1 create your account
	public void addAccount(int accountNumber,String name,double balance,long moibleNumber) {
		account = new LpuBank();
		account.setAccountNumber(accountNumber);
		account.setAccountName(name);
		account.setBalance(balance);
		account.setMobileNumber(moibleNumber);
		System.out.println("Account :"+accountNumber+" created successfully ");
		dao.addAccount(account);
		
		//save the transactions history
		Transactions transaction = new Transactions();
		transaction.setAccNo(accountNumber);
		transaction.setTransaction("You created an acount");
		tdao.saveTransaction(transaction);
		
	}
	//service 2 show or find your account
	public void showAccount(int accountNumber) {
		LpuBank fetched = dao.showAccount(accountNumber);
		System.out.println(fetched);
	}
	public LpuBank fetchAccount(int accountNumber) {
		LpuBank fetched = dao.showAccount(accountNumber);
		return fetched;
	}
	//service 3 deposit money in your account
	public void depositeMoney(int accountNumber,double money) {
		LpuBank accountToUpdate = fetchAccount(accountNumber);
		System.out.print("account no: "+accountNumber+" balance changed from "+accountToUpdate.getBalance()+" to ");
		accountToUpdate.setBalance(accountToUpdate.getBalance()+money);
		dao.updateBalance(accountToUpdate);
		System.out.println(accountToUpdate.getBalance());
		
		//save the transactions history
		Transactions transaction = new Transactions();
		transaction.setAccNo(accountNumber);
		transaction.setTransaction("You have  a deposit of "+money+ " into ur account");
		tdao.saveTransaction(transaction);
		
	}
	//service 4 withdraw money from your account
	public boolean withdrawMoney(int accountNumber,double money) {
		System.out.println("Do u think with draw executed");
		LpuBank accountToWithdraw = fetchAccount(accountNumber);
		if(accountToWithdraw.getBalance()-money>0) {
			System.out.print("account no: "+accountNumber+" balance changed from "+ accountToWithdraw.getBalance()+" to ");
			accountToWithdraw.setBalance(accountToWithdraw.getBalance()-money);
			dao.updateBalance(accountToWithdraw);
			System.out.println(accountToWithdraw.getBalance());
			
			//save the transactions history
			Transactions transaction = new Transactions();
			transaction.setAccNo(accountNumber);
			transaction.setTransaction("You have a withdrawl of "+money+" in your account");
			tdao.saveTransaction(transaction);
			return true;
		}
		else {
			System.out.println("Insufficient balance !! to transfer");
			return false;
		}
		
	}
	//service 5 delete money from your account
	public void transferMoney(int accN1,int accN2,double amount) {
//		LpuBank account1 = fetchAccount(accN1);
//		LpuBank account2 = fetchAccount(accN2);
		if(withdrawMoney(accN1,amount)) {
			depositeMoney(accN2,amount);
			System.out.println("Transaction complete ");
			
			//save the transactions history
			Transactions transaction = new Transactions();
			transaction.setAccNo(accN1);
			transaction.setTransaction(accN1+" Transferred money into accNo :"+accN2);
			tdao.saveTransaction(transaction);
		}
		else {
			System.out.println("Transfer unsuccessful!!! ");

		}
	}
	//service 6 view all the transactions
	public void viewAllTransactions() {
		java.util.List<Transactions>list = tdao.getAllTransactions();
		for(Transactions t:list)
			System.out.println(t.getAccNo()+" : "+t.getTransaction());
	}
}
