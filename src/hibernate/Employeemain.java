package hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Employeemain {
	public static void main(String[] args) {
		Configuration c1 = new Configuration();
		c1.configure("hibernate.cfg.xml");
		
		SessionFactory sf1 = c1.buildSessionFactory();
		Session s1 = sf1.openSession();
		
		Transaction t1 = s1.beginTransaction();
		
		Employee e1 = new Employee();
		e1.setEid(101);
		e1.setEname("Aisha Shaikh");
		e1.setEsal(100000);
		
		s1.save(e1);
		
		t1.commit();
		s1.close();
		
	}

}
