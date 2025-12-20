package com.hibernate.anotations.bean;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.hibernate.anotations.utils.HibernateUtils;

public class ConstructorExpressionMain {
	public static void main(String[] args) {
		try (SessionFactory factory = HibernateUtils.getSessionFactory();
				Session sessionobj = factory.openSession();)
		{
			String hqlquery3 = """
					select new com.hibernate.anotations.bean.CourseTitleandDuration(crs.title, crs.duration) from Course crs
					""";
			
			Query<CourseTitleandDuration> queryobj3 = sessionobj.createQuery(hqlquery3, CourseTitleandDuration.class);
			List<CourseTitleandDuration> courseDetails = queryobj3.getResultList();
			courseDetails.forEach(details->System.out.println(details));

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}