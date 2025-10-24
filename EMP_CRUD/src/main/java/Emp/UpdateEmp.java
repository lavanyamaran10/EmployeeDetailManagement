package Emp;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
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
 * Servlet implementation class UpdateEmp
 */

public class UpdateEmp extends HttpServlet {
	
	
	
	private Connection con;
	private PreparedStatement pstmt;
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
	
	   String query = "update emp set ename =? ,designation = ?,salary = ? where id = ?";
	   
	  
	
	   session = req.getSession();
	
	   String salary = req.getParameter("salary");
	   
	   if (session == null) {
		    System.out.println("Session is null");
		    resp.sendRedirect("errorPage.jsp");
		    return;
		}
	   
	   Employee e=(Employee)session.getAttribute("emp");
	   int empId = e.getId();
	   
	  
	   if (empId == 0) {
	       // Handle error: empId not found
		   System.out.println("empId is null in session");
	       resp.sendRedirect("errorPage.jsp"); // Redirect to an error page or handle as needed
	   }
	  
	   
	  
	   
		try {
			pstmt = con.prepareStatement(query);
			
			pstmt.setString(1, req.getParameter("ename"));
			pstmt.setString(2, req.getParameter("designation"));
			pstmt.setInt(3,Integer.parseInt(salary));
		//	pstmt.setInt(4, (int)session.getAttribute("id"));
			pstmt.setInt(4, empId);
			
			int x = pstmt.executeUpdate();
			
			if(x != 0) {
				resp.sendRedirect("fetchAll");
			}else {
				resp.sendRedirect("failure.html");
			}
			
		} catch (Exception f) {
		
			f.printStackTrace();
		}
		
 }
   
}
