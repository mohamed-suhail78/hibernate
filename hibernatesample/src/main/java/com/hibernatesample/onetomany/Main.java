package com.hibernatesample.onetomany;

	

	
	import org.hibernate.Session;
	import org.hibernate.Transaction;

	import java.time.LocalDate;

	public class Main {
	    public static void main(String[] args) {
	        Session session = Hibernateutil.getSessionFactory().openSession();
	        Transaction transaction = session.beginTransaction();

	        // Create employee
	        Employee emp = new Employee("Suhail", "IT");

	        // Create leaves
	        Leave leave1 = new Leave("Casual Leave", LocalDate.of(2025, 10, 25), LocalDate.of(2025, 10, 26));
	        Leave leave2 = new Leave("Medical Leave", LocalDate.of(2025, 11, 5), LocalDate.of(2025, 11, 6));

	        // Set relationships
	        leave1.setEmployee(emp);
	        leave2.setEmployee(emp);

	        emp.getLeaves().add(leave1);
	        emp.getLeaves().add(leave2);

	        // Save employee (cascades to leaves)
	        session.persist(emp);

	        transaction.commit();
	        session.close();

	        System.out.println("✅ Data inserted successfully!");
	    }
	}

