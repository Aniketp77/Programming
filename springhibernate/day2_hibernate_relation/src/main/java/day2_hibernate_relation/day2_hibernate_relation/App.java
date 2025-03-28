package day2_hibernate_relation.day2_hibernate_relation;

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
       employee e1 = new employee();
       e1.setEid(111);
       e1.setEname("vaishanavi");
       e1.setEmail("vaishanvi@123");
       e1.setEage("54");
       
       
       company c1= new company();
       c1.setCid(987);
       c1.setCname("tcs");
       c1.setCaddress("pune");
       
       e1.setC1(c1);
       
      Configuration con =new Configuration();
      con.configure("hibernate.cfg.xml");
      
      SessionFactory sf = con.buildSessionFactory();
      
      Session s = sf.openSession();
       
      s.save(e1);
      System.out.println(e1+"is inserted");
      s.beginTransaction().commit();;
       
    }
}
