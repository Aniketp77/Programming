package third;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import first.collage;


public class simplejava {

	public static void main(String[] args) {
		
		ApplicationContext c1= new ClassPathXmlApplicationContext("secound/config.xml"); 
		
		collage clg =(collage)c1.getBean("t1");
		clg.display();

	}

}
