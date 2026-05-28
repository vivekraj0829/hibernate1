package com.demo.app;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.demo.config.HibernateUtils;
import com.demo.model.Book;

import org.hibernate.Transaction;

public class HibernateDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  SessionFactory sessionFactory=HibernateUtils.getSessionFactory();
  Session session=null;
  Transaction tx=null;
Scanner sc=new Scanner(System.in);
try {
	System.out.println("enter book title");
	String title=sc.nextLine();
	System.out.println("enter price");
	int price=sc.nextInt();
	session=sessionFactory.openSession();
	  tx=session.beginTransaction();
	   Book book=new Book(title,price);
	   session.persist(book);
	   System.out.println(book);
	  tx.commit();
	  System.out.println("inserted successfully........");
  }
  catch (Exception e) {
	  if(tx!=null) {
		  tx.rollback();
	  }
	  System.out.println("Exception occured while inserting"+e.getMessage());
	  
  }
  finally {
	  if(session!=null) {
		  session.close();
	  }
  }
  
	}

}
