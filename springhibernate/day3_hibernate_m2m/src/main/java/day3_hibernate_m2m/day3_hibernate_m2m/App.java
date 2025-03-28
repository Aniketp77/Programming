package day3_hibernate_m2m.day3_hibernate_m2m;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class App 
{
    public static void main( String[] args )
    {
       
    	Configuration con = new Configuration();
    	
    	con.configure("hibernate.cfg.xml");
    	
    	SessionFactory sf =con.buildSessionFactory();
    	
    	Session s = sf.openSession();
    	
    	emps e1 = new emps();
    	e1.setEid(401);
    	e1.setEname("aniket");
    	e1.setEemail("aniket@123");
    	
    	emps e2 = new emps();
    	e2.setEid(402);
    	e2.setEname("tushar");
    	e2.setEemail("tushar@123");
    	
    	emps e3 = new emps();
    	e3.setEid(403);
    	e3.setEname("pratic");
    	e3.setEemail("pratic@123");
    	
    	projects p1 = new projects();
    	p1.setPid(501);
    	p1.setPname("king");
    	
    	projects p2 = new projects();
    	p2.setPid(502);
    	p2.setPname("queen");
    	
    	projects p3 = new projects();
    	p3.setPid(503);
    	p3.setPname("jocker");
    	
    	List<emps> l1 = new ArrayList<emps>();
    	l1.add(e1);
    	l1.add(e2);
    	l1.add(e1);
    	e1.setP1(l1);
    	

    	
    	List<projects> l2 = new ArrayList<projects>();
    	l2.add(p1);
    	l2.add(p2);
    	l2.add(p3);
    	p1.setE1(l2);
    	
    	
    	
    	s.beginTransaction().commit();;
    }
}
