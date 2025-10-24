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

import com.connection.Connection1;

/**
 * Servlet implementation class AddEmployee
 */
@WebServlet("/AddEmployee")
public class AddEmployee extends HttpServlet {
	private Connection con;
	private PreparedStatement pstmt;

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
		   String query = "insert into emp (ename,designation,salary) values (?,?,?)";
		
			int salary = Integer.parseInt(req.getParameter("salary"));
			
			try {
				pstmt = con.prepareStatement(query);
				
				pstmt.setString(1, req.getParameter("ename"));
				pstmt.setString(2, req.getParameter("designation"));
				pstmt.setInt(3, salary);
				int x = pstmt.executeUpdate();
				
				if(x != 0) {
					resp.sendRedirect("fetchAll");
				}else {
					resp.sendRedirect("failure.html");
				}
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
				
		}

}
