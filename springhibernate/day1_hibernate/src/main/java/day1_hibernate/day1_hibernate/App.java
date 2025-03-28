package day1_hibernate.day1_hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
        student s1 = new student();
        
        s1.setSid(11);
        s1.setSname("abhi");
        s1.setEmail("abhi@123");
        
        Configuration con = new Configuration();
        con.configure("hibernate.cfg.xml");
        
       SessionFactory sf = con.buildSessionFactory();
        Session ss= sf.openSession();
       ss.save(s1);
       
       ss.beginTransaction().commit();;
    }
}
