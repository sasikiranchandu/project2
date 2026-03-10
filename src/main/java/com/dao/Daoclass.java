package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.connectio.DbConnection;
import com.model.Emploe;

public class Daoclass implements Daointerface {
	Connection con;
	String status = "fail";

	@Override
	public String insertemp(Emploe e) {

		try {
			con = DbConnection.connection();

			PreparedStatement pd = con.prepareStatement("insert into emploe values(?,?,?,?,?)");
			pd.setInt(1, e.getEid());
			pd.setString(2, e.getPassword());
			pd.setString(3, e.getEname());
			pd.setInt(4, e.getAge());
			pd.setString(5, e.getEmail());
			int n = pd.executeUpdate();
			if (n > 0) {
				status = "sucess";
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return status;
	}

	public Emploe getidbyuser(Emploe e1) {
		 Emploe emp = null;
		    try {
		        con = DbConnection.connection();

		        PreparedStatement pd = con.prepareStatement(
		                "select * from emploe where eid=? and password=?");

		        pd.setInt(1, e1.getEid());
		        pd.setString(2, e1.getPassword());

		        ResultSet r = pd.executeQuery();

		        if (r.next()) {
		        	emp = new Emploe();
		            emp.setEid(r.getInt("eid"));
		            emp.setPassword(r.getString("password"));
		            emp.setEname(r.getString("ename"));
		            emp.setAge(r.getInt("age"));
		            emp.setEmail(r.getString("mail"));

		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return emp;
		}
	}


