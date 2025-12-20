package com.hibernate.association.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.association.entity.Student;
import com.hibernate.association.utils.HibernateUtils;

public class StudentMain {

	public static void main(String[] args) {
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)
		{ 
			Transaction tx = sessionobj.beginTransaction();
			
			Student s1 = new Student(null , "James", null);
			Student s2 = new Student(null , "Jack", null);
			Student s3 = new Student(null , "Gavin", null);
			
			sessionobj.persist(s1);
			sessionobj.persist(s2);
			sessionobj.persist(s3);
			
			tx.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
