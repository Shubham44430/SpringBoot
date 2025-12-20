package com.hibernate.anotations.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.hibernate.anotations.entity.Course;
import com.hibernate.anotations.utils.HibernateUtils;

public class CourseMain {

	public static void main(String[] args) {
		try (SessionFactory factoryobj = HibernateUtils.getSessionFactory();
				Session sessionobj = factoryobj.openSession();)

		{
			Transaction tx = sessionobj.beginTransaction();

          // TO INSERT THE DATA
//			Course courseobj1 = new Course(null , "DotNet" ,80 , 45000); 
//			Course courseobj2= new Course(null , "java" ,80 , 45000); 
//			Course courseobj3 = new Course(null , "sdm" ,80 , 45000); 
//			Course courseobj4 = new Course(null , "sprind" ,80 , 45000); 
//			Course courseobj5 = new Course(null , "frontend" ,80 , 45000); 
//			Course courseobj6 = new Course(null , "Apttitude" ,80 , 45000); 
//			sessionobj.persist(courseobj1);    //for insert data 
//			sessionobj.persist(courseobj2);    //for insert data 
//			sessionobj.persist(courseobj3);    //for insert data 
//			sessionobj.persist(courseobj4);    //for insert data 
//			sessionobj.persist(courseobj5);    //for insert data 
//			sessionobj.persist(courseobj6);    //for insert data 
//			System.out.println("Data Is Inserted");

//          // TO DELETE THE DATA
//			Object did = 5;
//			Course courseobj1 = sessionobj.get(Course.class, 1015);
//			Course courseobj2 = sessionobj.get(Course.class, 1013);
//			Course courseobj3 = sessionobj.get(Course.class, 1014);
//			sessionobj.remove(courseobj1); //delete by id
//			sessionobj.remove(courseobj2);
//			sessionobj.remove(courseobj3);
//			System.out.println("Data Is Deleted");

//			// TO FIND THE DATA
//			Object ID = 10;
//			Course findobj = sessionobj.find(Course.class, ID);     // For find or retrive the data specify by that id or anyother										// other
//			if (findobj != null) {
//				System.out.println(findobj);
//			} else {
//				System.out.println("Not FIND");
//			}

//          // TO UPDATE THE DATA
//			Object id = 5;
//			Course modify = sessionobj.find(Course.class, id);     // For find or retrive the data specify by that id or anyother										// other
//			if (modify != null) {
//				modify.setFees(55000);           //setter from Course Entity
//				System.out.println(modify);
//			} else {
//				System.out.println("Not UPDATE");
//			}

			tx.commit();
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

}