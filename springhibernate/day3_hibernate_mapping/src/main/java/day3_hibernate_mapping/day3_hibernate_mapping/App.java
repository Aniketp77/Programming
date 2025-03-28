package day3_hibernate_mapping.day3_hibernate_mapping;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       Configuration con = new Configuration();
       con.configure("hibernate.cfg.xml");
       
       SessionFactory sf =  con.buildSessionFactory();
       
       Session s =sf.openSession(); 
       
		/*
		 * fan f1 = new fan(); f1.setFid(11); f1.setFname("usha");
		 * 
		 * 
		 * people p1 = new people(); p1.setPid(1); p1.setPname("aniket");
		 * p1.setPemail("aniket@123"); p1.setF1(f1);
		 * 
		 * people p2 = new people(); p2.setPid(2); p2.setPname("vishal");
		 * p2.setPemail("vishal@123"); p2.setF1(f1);
		 * 
		 * people p3 = new people(); p3.setPid(3); p3.setPname("vaishnavi");
		 * p3.setPemail("vaishavi@123"); p3.setF1(f1);
		 * 
		 * List<people> l1= new ArrayList<people>(); l1.add(p1); l1.add(p2); l1.add(p3);
		 * 
		 * f1.setP1(l1);
		 * 
		 * s.save(f1); s.save(p1); s.save(p2); s.save(p3);
		 */
      
		/*
		 * people pk = (people)s.get(people.class, 1);
		 * System.out.println(pk.getF1().getFname());
		 */
       
      fan f1 = (fan) s.get(fan.class,11);
      for(people p1 : f1.getP1()) 
      {
    	  System.out.println(p1.getPname());
      }
      
      s.beginTransaction().commit();
  
    }
}
