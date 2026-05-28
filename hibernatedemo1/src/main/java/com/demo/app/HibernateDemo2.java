package com.demo.app;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.demo.config.HibernateUtils;
import com.demo.model.Book;

import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class HibernateDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
  SessionFactory sessionFactory=HibernateUtils.getSessionFactory();
  Session session=null;
  Transaction tx=null;
Scanner sc=new Scanner(System.in);
try {

	session=sessionFactory.openSession();
	Query<Book> query= session.createQuery("from Book",Book.class);
	List<Book> bookList=query.getResultList();
	bookList.forEach(System.out::println);
	long count=query.getResultCount();
	System.out.println("total numnber of rows="+count);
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
