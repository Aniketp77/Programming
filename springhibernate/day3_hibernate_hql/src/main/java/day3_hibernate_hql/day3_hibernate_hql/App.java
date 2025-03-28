package day3_hibernate_hql.day3_hibernate_hql;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {

		Configuration con = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sf = con.buildSessionFactory();

		Session s = sf.openSession();

		/*
		 * emp e1 = new emp(); e1.setEid(403); e1.setEname("vaishanavi");
		 * e1.setEemail("vaishanavi@123"); e1.setEpass("3214");
		 * 
		 * s.save(e1);
		 */

		/*
		 * emp e1 =(emp)s.get(emp.class,401); System.out.println(e1);
		 */

		/*
		 * List<emp> l1 =s.createQuery("from emp").list();
		 * 
		 * System.out.println(l1);
		 */

		/*
		 * String sql = "from emp where ename='aniket'";
		 * 
		 * Query q1 = s.createQuery(sql);
		 * 
		 * List<emp> l1 = q1.list(); System.out.println(l1);
		 */

		/*
		 * String sql = "delete from emp where ename='vishal'";
		 * 
		 * Query q1 = s.createQuery(sql);
		 * 
		 * q1.executeUpdate(); System.out.println("record deleted");
		 */

		
		/*
		 * Scanner s1 = new Scanner(System.in); System.out.println("enter name"); String
		 * x=s1.next();
		 * 
		 * Query q1 = s.createQuery("delete from emp where ename:z");
		 * 
		 * q1.setParameter("z", x);
		 * 
		 * q1.executeUpdate(); System.out.println("delete record");
		 */

		/*
		 * String psw = "aniket123"; String z="aniket";
		 * 
		 * Query q1 = s.createQuery("update emp set epass=:a where ename=:b");
		 * q1.setParameter("a", psw); q1.setParameter("b", z);
		 * 
		 * q1.executeUpdate(); System.out.println("updated");
		 */

		
		 s.beginTransaction().commit(); 

	}
}
