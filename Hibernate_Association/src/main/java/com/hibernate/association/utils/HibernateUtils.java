package com.hibernate.association.utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.association.entity.Certification;
import com.hibernate.association.entity.Department;
import com.hibernate.association.entity.Employee;
import com.hibernate.association.entity.Passport;
import com.hibernate.association.entity.Person;
import com.hibernate.association.entity.Student;

public class HibernateUtils {
	public static SessionFactory getSessionFactory()
	{
		Configuration conf = new Configuration();
		
//		Similar to the hibernate annotations but in this we can use the JPA Annotations
//		conf.setProperty("name", "value"); 

		conf.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
		conf.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/Associations");
		conf.setProperty("hibernate.connection.username", "root");
		conf.setProperty("hibernate.connection.password", "root");
		conf.setProperty("hibernate.hbm2ddl.auto", "update");
		conf.setProperty("hibernate.show_sql", "true");
		conf.addAnnotatedClasses(Person.class,Passport.class,Employee.class,Department.class,Student.class,Certification.class); // <mapping resource="Course.hbm.xml"/> in hibernate Annotations
		SessionFactory factory = conf.buildSessionFactory();
		return factory;
	}
}