package com.hibernate.association.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.association.entity.Department;
import com.hibernate.association.utils.HibernateUtils;

public class DepartmentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)

		{
			Transaction tx = sessionobj.beginTransaction();
			
		Department d1 = new Department(null ,"IT",null); 
		Department d2 = new Department(null ,"EXTC",null); 
		
		sessionobj.persist(d1);
		sessionobj.persist(d2);
		
		tx.commit();
	}
	catch (Exception e) {
		e.printStackTrace();
	// TODO: handle exception
	}
	}

}
