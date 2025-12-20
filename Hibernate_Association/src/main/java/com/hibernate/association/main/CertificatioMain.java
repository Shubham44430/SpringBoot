package com.hibernate.association.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.association.entity.Certification;
import com.hibernate.association.utils.HibernateUtils;

public class CertificatioMain {

	public static void main(String[] args) {
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)
		{ 
			Transaction tx = sessionobj.beginTransaction();
			
			Certification cer1 = new Certification(null, "OCJP",null);
			Certification cer2 = new Certification(null, "NLP",null);
			Certification cer3 = new Certification(null, "DevOps",null);
			
			sessionobj.persist(cer1);
			sessionobj.persist(cer2);
			sessionobj.persist(cer3);
			
			tx.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
