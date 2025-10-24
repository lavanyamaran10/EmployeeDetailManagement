package com.Emp;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.connection.Connection1;
import com.employee.Employee;

/**
 * Servlet implementation class EditEmp
 */

public class EditEmp extends HttpServlet {
	
	private Connection con;
	
	private PreparedStatement pstmt;

	private ResultSet result;

	private HttpSession session;
	


	@Override
	public void init() throws ServletException {
		try {
			con = Connection1.requestCon();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		String id = req.getParameter("id");
//		req.getSession().setAttribute("id", id);
//		resp.sendRedirect("editPage.jsp");
		 String query = "select * from emp where id = ?";
		 
		
		   try{
		
			 
			   session = req.getSession();
			   
			   int id = Integer.parseInt(req.getParameter("id"));
			   pstmt = con.prepareStatement(query);
			   pstmt.setInt(1,id);
			   result =pstmt.executeQuery();
			   
			   if(result.next()) {
				   Employee e = new Employee(result.getInt("id"),result.getString("ename"),
						   result.getString("designation"),result.getInt("salary"));
				   
				    session.setAttribute("id",id); // Ensure it's an Integer
				    
				    session.setAttribute("emp", e);
				    
				    resp.sendRedirect("editPage.jsp");
				   
			   }
			   
			   
			    
			   
		   }catch(Exception e) {
			   e.printStackTrace();
			   
		   }
	}
	
}