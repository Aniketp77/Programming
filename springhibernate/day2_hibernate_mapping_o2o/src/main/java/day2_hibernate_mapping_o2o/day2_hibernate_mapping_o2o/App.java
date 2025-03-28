package day2_hibernate_mapping_o2o.day2_hibernate_mapping_o2o;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	
    	Configuration cfg = new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	
    	SessionFactory sf = cfg.buildSessionFactory();
    	
    	Session s = sf.openSession();
    	
		/*
		 * doctor d1 = new doctor(); patient p1 = new patient();
		 * 
		 * d1.setDid(1); d1.setDname("shukla"); d1.setDemail("shukla@123");
		 * d1.setDedu("mbbs"); d1.setP1(p1);
		 * 
		 * p1.setPid(123); p1.setPname("nikil"); p1.setPaddress("bgm"); p1.setD1(d1);
		 * 
		 * 
		 * s.save(d1); s.save(p1);
		 */
        
      patient p =(patient)s.get(patient.class, 123);
      
        
      System.out.println(p.getD1().getDname());
        s.beginTransaction().commit();
        
    }
}
