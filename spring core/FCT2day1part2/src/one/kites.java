package one;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class kites {

	public static void main(String[] args) {
	ApplicationContext c1 = new ClassPathXmlApplicationContext("applicationcontant.xml");	
	
		matro m1 =(matro) c1.getBean("k1");
		 m1.disp();
		 
	}
}
