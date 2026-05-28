package com.demo.app;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.demo.config.HibernateUtils;
import com.demo.model.Customer;
import com.demo.model.Order;

public class CustomerMain {

	public static void main(String[] args) {
	
		SessionFactory sessionFactory=HibernateUtils.getSessionFactory();
		Scanner sc=new Scanner(System.in);
		Transaction tx=null;
		
		try(Session session=sessionFactory.openSession();){
//			tx=session.beginTransaction();
//			Customer customer1=new Customer("tom","tom@gmail.com","9701686812");
//			Order order1=new Order("laptop",95000);
//			Order order2=new Order("mobile",95000);
//			order1.setCustomer(customer1);
//			order2.setCustomer(customer1);
//			customer1.setOrderList(Arrays.asList(order1,order2));
//			session.persist(customer1);
//			tx.commit();
			Customer customer=session.find(Customer.class, 1);
			System.out.println("customer details");
			System.out.println("customer id"+customer.getCustomerId());
			System.out.println("customer id"+customer.getCustomerName());
			System.out.println("customer id"+customer.getEmailId());
			System.out.println("customer id"+customer.getMoobileNumber());
			List<Order> orderList=customer.getOrderList();
			for(Order order:orderList) {
				System.out.printf("%-10s%-20s%-10s\n",order.getOrderId(),order.getProduct(),order.getAmount());
			}
			}
         catch(Exception e) {
        	 if(tx!=null) {
 				tx.rollback();
 			}
 			System.out.println("Exception Occured ...." +e.getMessage());
 			e.printStackTrace();
         }
	}

}
