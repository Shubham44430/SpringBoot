package com.hibernate.association.main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.association.entity.Department;
import com.hibernate.association.entity.Employee;
import com.hibernate.association.utils.HibernateUtils;

public class LinkEmployeeToDepartment {
	public static void main(String[] args) {
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)

		{
			Transaction tX = sessionobj.beginTransaction();
			
			Employee emp1= sessionobj.find(Employee.class, 1);
			Employee emp2= sessionobj.find(Employee.class, 2);
			Employee emp3= sessionobj.find(Employee.class, 3);
			Employee emp4= sessionobj.find(Employee.class, 4);
			Employee emp5= sessionobj.find(Employee.class, 5);
			
			Department d1 = sessionobj.find(Department.class, 1);
			Department d2 = sessionobj.find(Department.class, 2	);
			
//			// There are 2 methods to link 
//			//1) by using add 1 employee at a time 
//			d1.AddEmployee(emp1);
//			d1.AddEmployee(emp3);
//			d2.AddEmployee(emp2);
//			d2.AddEmployee(emp4);
//			d2.AddEmployee(emp5);
			
			//2) by using collection
			List<Employee> employees= new ArrayList<Employee>();
			employees.add(emp5);
			employees.add(emp4);
			employees.add(emp2);
			d2.setEmp(employees);
			
			d1.AddEmployee(emp1);
			d1.AddEmployee(emp3);
			
			
			tX.commit();
	}
	catch (Exception e) {
		e.printStackTrace();
		}
	}
}