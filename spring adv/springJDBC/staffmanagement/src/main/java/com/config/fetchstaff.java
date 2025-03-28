package com.config;



import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.model.staff;

public class fetchstaff implements RowMapper<staff>{

	@Override
	public staff mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		staff s1 = new staff();
		//how
		s1.setSid(rs.getString(1));
		s1.setSname(rs.getString(2));
		s1.setSemail(rs.getString(3));
		s1.setSpass(rs.getString(4));
		s1.setScpass(rs.getString(5));
		s1.setScity(rs.getString(6));
		s1.setSgender(rs.getString(7));
		return s1;
	}

}
