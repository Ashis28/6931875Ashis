package com.capg.dao;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.classic.Session;
import java.util.List;

import com.capg.beamclass.Transactions;

public class TransactionDAO {
	SessionFactory sf = new AnnotationConfiguration().configure("hibernate.cfg.xml").buildSessionFactory();
	public void saveTransaction(Transactions transaction) {
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		session.save(transaction);
		tx.commit();
		session.close();
	}
	public List<Transactions> getAllTransactions(){
		Session session = sf.openSession();
		return session.createQuery("from Transactions").list();
	}
	
}
