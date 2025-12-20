package com.hibernate.association.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.association.entity.Certification;
import com.hibernate.association.entity.Student;
import com.hibernate.association.utils.HibernateUtils;

public class LinkStudentswithCertification {

	public static void main(String[] args) {
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)
		{ 
			Transaction tx = sessionobj.beginTransaction();
			
		  	Student james = sessionobj.find(Student.class, 1);
		  	Student jack = sessionobj.find(Student.class, 2);
		  	Student gavin = sessionobj.find(Student.class, 3);
		  	
		  	Certification ocjp = sessionobj.find(Certification.class, 1);
		  	Certification nlp = sessionobj.find(Certification.class, 2);
		  	Certification devops = sessionobj.find(Certification.class, 3);
		  	
		  	
		  	james.AddCertificate(ocjp);
		  	james.AddCertificate(devops);
		  	gavin.AddCertificate(devops);
		  	gavin.AddCertificate(ocjp);
		  	jack.AddCertificate(nlp);
			
			tx.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
