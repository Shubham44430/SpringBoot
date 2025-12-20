package com.hibernate.anotations.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.hibernate.anotations.utils.HibernateUtils;

public class SelectClouseMain {
	public static void main(String[] args) {
		try (SessionFactory factory = HibernateUtils.getSessionFactory();
				Session sessionobj = factory.openSession();)
		{
			String hqlquery2 = "select crs.title, crs.duration,crs.fees from Course crs"; // Select clouse
			Query<Object[]> queryobj2 = sessionobj.createQuery(hqlquery2, Object[].class);
			List<Object[]> courseDetails = queryobj2.getResultList();
			courseDetails.forEach(details->System.out.println(details[0]+" " +details[1]+" "+ details[2]));

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}
