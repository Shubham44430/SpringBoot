package com.hibernate.association.main;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.association.entity.Passport;
import com.hibernate.association.utils.HibernateUtils;

public class PassportMain {

	

	public static void main(String[] args) {
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)

		{
		  LocalDate expdate	 = LocalDate.now().plus(3,ChronoUnit.YEARS);
		  LocalDate expdate1 = LocalDate.now().plus(4,ChronoUnit.YEARS);
		  LocalDate expdate2 = LocalDate.now().plus(5,ChronoUnit.YEARS);
		  
		  Passport passprot  = new Passport(null, "Amit", expdate);
		  Passport passprot1 = new Passport(null, "saket", expdate1);
		  Passport passprot2 = new Passport(null, "bala", expdate2);
		  
		  
		  Transaction tx = sessionobj.beginTransaction();
		  sessionobj.persist(passprot);
		  sessionobj.persist(passprot1);
		  sessionobj.persist(passprot2);
		  tx.commit();
		}
		catch (Exception e) {
			e.printStackTrace();
		// TODO: handle exception
		}
		}
		
	}