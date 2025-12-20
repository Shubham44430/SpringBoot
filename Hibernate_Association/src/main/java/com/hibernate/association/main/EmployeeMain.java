package com.hibernate.association.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.association.entity.Employee;
import com.hibernate.association.utils.HibernateUtils;

public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)

		{
			Transaction tx = sessionobj.beginTransaction();
				
			Employee emp1 = new Employee(null,"james",15000);
			Employee emp2 = new Employee(null,"janardhan",25000);
			Employee emp3 = new Employee(null,"jill",35000);
			Employee emp4 = new Employee(null,"jack",45000);
			Employee emp5 = new Employee(null,"jamyy",50000);
			
			sessionobj.persist(emp1);
			sessionobj.persist(emp2);
			sessionobj.persist(emp3);
			sessionobj.persist(emp4);
			sessionobj.persist(emp5);
			
			tx.commit();
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}
}
