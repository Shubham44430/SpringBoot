package com.hibernate.anotations.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.hibernate.anotations.entity.Course;
import com.hibernate.anotations.utils.HibernateUtils;

public class FromClauseMain {
	public static void main(String[] args) {
		try(SessionFactory factory = HibernateUtils.getSessionFactory();
				Session sessionobj = factory.openSession();
				)
		{
			String hqlquery = "From Course crs";       //From clouse
			Query<Course> queryobj = sessionobj.createQuery(hqlquery, Course.class);
		
			List<Course> courelist = queryobj.getResultList();
			courelist.forEach(course -> System.out.println(course));
			System.out.println("---------------------------------------------------------------");
			courelist.forEach(course -> System.out.println(course.getTitle()));
		
			
			
		}
		catch (Exception e) {
			// TODO: handle exception
		e.printStackTrace();
		}
	}

}
