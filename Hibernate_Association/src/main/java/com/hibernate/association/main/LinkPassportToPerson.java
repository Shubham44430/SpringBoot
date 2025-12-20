package com.hibernate.association.main;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.association.entity.Passport;
import com.hibernate.association.entity.Person;
import com.hibernate.association.utils.HibernateUtils;

public class LinkPassportToPerson {

	public static void main(String[] args) {
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)

		{

		  Transaction tx = sessionobj.beginTransaction();
	
		  // Fetch the Passoports
		  String p  = "ab572d49-f0a0-4fb7-80af-25739b66775f";
		  String p1	= "8d9cc0b1-cdf4-4881-9951-0dfa428c0116";
		  String p2 = "3fac1ba9-f9ad-42d4-ab30-5c15f75f25dc";
		  
		  Passport pop  = sessionobj.find(Passport.class, p);
		  Passport pop1 = sessionobj.find(Passport.class, p1);
		  Passport pop2 = sessionobj.find(Passport.class, p2);		  

		  //Fetch the Pesron
		  
		  Person pe  = sessionobj.find(Person.class, 1);
		  Person pe1 = sessionobj.find(Person.class, 2);
		  Person pe2 = sessionobj.find(Person.class, 3);
		  
		  pe.setPassportDetails(pop);
		  pe1.setPassportDetails(pop1);
		  pe2.setPassportDetails(pop2);
		  
		  
		  tx.commit();
		}
		catch (Exception e) {
			e.printStackTrace();
		// TODO: handle exception
		}

	}

}
