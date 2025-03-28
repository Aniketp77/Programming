package text.dao;

import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;

import jdbc.customer;

public class customerdao {

	JdbcTemplate t1;
	
	public void setT1(JdbcTemplate t1) {
		this.t1 = t1;
	}

	public void saveinfo(customer c1) {
		
		String s1=UUID.randomUUID().toString();
//		s1=s1.substring(0, 3);
		t1.update("insert into customer values('"+s1+"','"+c1.getCname()+"','"+c1.getCemail()+"','"+c1.getCpass()+"','"+c1.getCcpass()+"')");
		
	}
	
}
