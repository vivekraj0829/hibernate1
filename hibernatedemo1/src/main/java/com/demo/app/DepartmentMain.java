package com.demo.app;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.exception.ConstraintViolationException;

import com.demo.config.HibernateUtils;
import com.demo.model.Book;
import com.demo.model.Department;

public class DepartmentMain {

	public static void main(String[] args) {
		SessionFactory sessionFactory=HibernateUtils.getSessionFactory();
//		  Session session=null;
		Scanner sc=new Scanner(System.in);
		  Transaction tx=null;
	
		try ( Session session=sessionFactory.openSession();){
			tx=session.beginTransaction();
			System.out.println("enter department number");
			int departmentId=sc.nextInt();
			sc.nextLine();
			System.out.println("enter department name");
			String departmentName=sc.nextLine();
			if(departmentName ==null || departmentName.isBlank()) {
				System.out.println("Department must be not nul ");
			}
			else {
			Department department=new Department(departmentId,departmentName);
			session.persist(department);
			tx.commit();
			System.out.println("department saved ");
			}
	
		  }
		catch(ConstraintViolationException e) {
			System.out.println("error department  number already exist ");
		}
		  catch (Exception e) {
			  if(tx!=null) {
				  tx.rollback();
			  }
			  System.out.println("Exception occured while inserting"+e.getMessage());
			  
		  }
	}

}
