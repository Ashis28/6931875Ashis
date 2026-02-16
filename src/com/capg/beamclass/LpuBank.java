package com.capg.beamclass;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "bank_database")
public class LpuBank {
	@Id
	@Column(name = "accountNumber")
    private int accountNumber;

    @Column(name = "name", length = 20, nullable = false)
    private String accountName;

    @Column(name = "mobile", nullable = false)
    private long mobileNumber;

    @Column(name = "balance")
    private double balance;
	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	public long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	@Override
	public String toString() {
		return accountNumber + ", name : "+accountName + ", mobile : "+ mobileNumber + ", balance "+balance;
	}
	
}
