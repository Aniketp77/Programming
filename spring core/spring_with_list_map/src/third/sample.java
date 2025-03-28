package third;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import first.collage;

public class sample {

	public static void main(String[] args) {

	    ApplicationContext c1 = new ClassPathXmlApplicationContext("secound/config.xml");

        collage c = (collage) c1.getBean("t2");
        c.display(); // This will print both the list of departments and the faculty map
    }
	}
