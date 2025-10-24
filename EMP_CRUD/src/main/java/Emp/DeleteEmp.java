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
 * Servlet implementation class DeleteEmp
 */

public class DeleteEmp extends HttpServlet {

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
			   String query = "delete from emp where id = ?";
			   
			 
				
				try {
					
					int id = Integer.parseInt(req.getParameter("id"));
					pstmt = con.prepareStatement(query);
					pstmt.setInt(1, id);
					int i = pstmt.executeUpdate();
					if(i !=0) {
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
