package com.hibernate.association.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.association.entity.Person;
import com.hibernate.association.utils.HibernateUtils;

public class PersonMain {
	public static void main(String[] args) {
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)

		{ 
			Transaction tx = sessionobj.beginTransaction();
			Person p = new Person(null,"Amit" ,"Amit@gmail.com",null );
			Person p1 = new Person(null,"Saket" ,"Saket@gmail.com",null );
			Person p2 = new Person(null,"bala" ,"bala@gmail.com",null );
			sessionobj.persist(p);
			sessionobj.persist(p1);
			sessionobj.persist(p2);
			tx.commit();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}