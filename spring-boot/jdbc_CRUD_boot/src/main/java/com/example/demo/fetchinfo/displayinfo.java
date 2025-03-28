package com.example.demo.fetchinfo;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.example.demo.models.student;

public class displayinfo implements RowMapper<student>{

	@Override
	public student mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		student s1= new student();
		s1.setSid(rs.getInt(1));
		s1.setSname(rs.getString(2));
		s1.setSpass(rs.getString(3));
		s1.setScpass(rs.getString(4));
		s1.setSgender(rs.getString(5));
		s1.setSemail(rs.getString(6));
		s1.setSnumber(rs.getString(7));
		s1.setSaddress(rs.getString(8));
		
		
		return s1;
	}

}
