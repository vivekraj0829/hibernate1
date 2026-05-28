package com.demo.app;

import java.util.List;
import java.util.Scanner;

import org.hibernate.ObjectNotFoundException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.demo.config.HibernateUtils;
import com.demo.model.Book;

public class HibernateDemo4 {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory=HibernateUtils.getSessionFactory();
		Transaction tx=null;
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter Book Id");
//		int id=sc.nextInt();
		String hql="from Book where price>=100";
		try(Session session=sessionFactory.openSession();){
			List<Book> bookList=session.createQuery(hql,Book.class).list();
			bookList.forEach(System.out::println);
			session.createQuery("from Book where bookId=5",Book.class)
			.list().forEach(System.out::println);
			session.createQuery("from Book where bookName='java'",Book.class)
			.list().forEach(System.out::println);
			Book book1=session.createQuery("from Book  where bookId=5",Book.class).uniqueResult();
			System.out.println(book1);
			
		}
        
		catch(Exception e) {
			System.out.println("Exception Occured.."+e.getMessage());
			e.printStackTrace();
			
		}
		
		
		}
		
		
	}
