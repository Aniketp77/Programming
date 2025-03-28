package third;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import first.bus;

public class sample {

	public static void main(String[] args) {
	ApplicationContext a1 =new ClassPathXmlApplicationContext("secound/config.xml");
	
	bus b1=(bus)a1.getBean("k1");
	b1.display();
	

	}

}
