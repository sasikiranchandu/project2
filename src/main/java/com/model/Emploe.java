package com.model;

public class Emploe {
	private int eid;
	private String ename;
	private int age;
	private String mail;
	private String password;

	public String getPassword() {
		return password;
	}

	public void setPassword(String password2) {
		this.password = password2;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getEmail() {
		return mail;
	}

	public void setEmail(String mail) {
		this.mail = mail;
	}

	@Override
	public String toString() {
		return "Emploe [eid=" + eid + ", ename=" + ename + ", age=" + age + ", mail=" + mail + "]";
	}

}
