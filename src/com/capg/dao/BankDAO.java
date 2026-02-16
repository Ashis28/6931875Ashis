package com.capg.dao;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.classic.Session;

import com.capg.beamclass.LpuBank;

public class BankDAO {
	
	SessionFactory sf = new AnnotationConfiguration().configure("hibernate.cfg.xml").buildSessionFactory();
	public void addAccount(LpuBank account) {
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		session.save(account);
		tx.commit();
		session.close();
	}
	public LpuBank showAccount(int accountNumber) {
		Session session = sf.openSession();
		LpuBank account = (LpuBank)session.get(LpuBank.class,accountNumber);
//		System.out.println("the dao returned account is "+account.getAccountName());
		session.close();
		
		return account;
	}
	public void updateBalance(LpuBank account) {
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		session.update(account);
		tx.commit();
		session.close();
	}

}
