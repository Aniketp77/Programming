package com.example.demo.models;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

@Entity
public class Users {

//    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-generate ID
    @Id
	private String uid;
	private String uname;
	private String uemail;
	private String uaddress;
	@Transient
	private List<Product> productinfo =new ArrayList<Product>();
	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public String getUemail() {
		return uemail;
	}
	public void setUemail(String uemail) {
		this.uemail = uemail;
	}
	public String getUaddress() {
		return uaddress;
	}
	public void setUaddress(String uaddress) {
		this.uaddress = uaddress;
	}
	public List<Product> getProductinfo() {
		return productinfo;
	}
	public void setProductinfo(List<Product> productinfo) {
		this.productinfo = productinfo;
	}
	public Users(String uid, String uname, String uemail, String uaddress, List<Product> productinfo) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.uemail = uemail;
		this.uaddress = uaddress;
		this.productinfo = productinfo;
	}
	public Users() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Users [uid=" + uid + ", uname=" + uname + ", uemail=" + uemail + ", uaddress=" + uaddress
				+ ", productinfo=" + productinfo + "]";
	}
	
	
	
	
}
