package day2_hibernate_crud.day2_hibernate_crud;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
		/*
		 * customer c1 = new customer(); c1.setCid(112); c1.setCname("vishal");
		 * c1.setCage("23");
		 */
        
        Configuration con = new Configuration();
        con.configure("hibernate.cfg.xml");
        
        SessionFactory sf = con.buildSessionFactory();
        Session s = sf.openSession();
       
        //CRUD OPRATION
        
		/*
		 * customer cm = (customer)s.get(customer.class, 112); cm.setCname("aniket");
		 * System.out.println(cm);
		 */
        
		/*
		 * customer cm = (customer)s.get(customer.class, 111); s.delete(cm);
		 * System.out.println(cm);
		 */

        
        
		/*
		 * customer cm = (customer)s.get(customer.class, 111); System.out.println(cm);
		 */
        
        
		/*
		 * List li=s.createQuery("from customer").list(); System.out.println(li);
		 */
        
        
//        s.save(c1);
        
        s.beginTransaction().commit();
    }
}
