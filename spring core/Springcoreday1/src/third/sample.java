package third;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import first.collage;
import first.staff;

public class sample {

	public static void main(String[] args) {
		
	 ApplicationContext c1 = new ClassPathXmlApplicationContext("secound/config.xml");
		
		staff s=(staff) c1.getBean("t1"); //it creating object and stores in reference variable 
		s.display();
		
		collage c =(collage) c1.getBean("t2");
		c.display();

	}

}
