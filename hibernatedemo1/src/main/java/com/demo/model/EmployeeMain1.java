package com.demo.model;



	import java.util.Scanner;

	import org.hibernate.Session;
	import org.hibernate.SessionFactory;
	import org.hibernate.Transaction;
	import org.hibernate.exception.ConstraintViolationException;

	import com.demo.config.HibernateUtils;
	import com.demo.model.Department;

	public class EmployeeMain1 {

		public static void main(String[] args) {
			SessionFactory sessionFactory=HibernateUtils.getSessionFactory();
			Scanner sc=new Scanner(System.in);
			Transaction tx=null;
			
			try(Session session=sessionFactory.openSession();){
				tx=session.beginTransaction();
				System.out.println("Enter employee number");
				int employeeId=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter employee Name");
				String employeeName=sc.nextLine();
				System.out.println("Enter employee salary");
				int salary=sc.nextInt();
				System.out.println("Enter employee dept id");
				int departmentId=sc.nextInt();
			     Department dept=session.find(Department.class, departmentId);
				if(dept==null) {
				
				System.out.println("Department not exist "+departmentId);
				}
				else {
					Employee emp1=new Employee(employeeId,employeeName,salary,dept);
					tx=session.beginTransaction();
					session.persist(emp1);
					tx.commit();
					System.out.println("nem employee created");
					}
			}
			catch (Exception e) {
			if(tx!=null) {
				tx.rollback();
			}
			System.out.println("Exception Occured ...." +e.getMessage());
			e.printStackTrace();
		}
}
}
