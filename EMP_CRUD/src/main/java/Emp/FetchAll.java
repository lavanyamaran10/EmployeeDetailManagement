package Emp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.connection.Connection1;
import com.employee.Employee;

/**
 * Servlet implementation class FetchAll
 */
public class FetchAll extends HttpServlet {
	
	private Connection con;
	private PreparedStatement pstmt;
	private Statement stmt;
	private ResultSet result;
	private PrintWriter pw;
	private ArrayList<Employee> empList = new ArrayList<Employee>();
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
		String query = "select * from emp";
		pw = resp.getWriter();
		resp.setContentType("text/html"); // Set content type to HTML
		
		try {
			stmt = con.createStatement();
			result = stmt.executeQuery(query);
			empList.clear();
			while(result.next()) {
				empList.add(new Employee(result.getInt("id"),result.getString("ename"),result.getString("designation"),result.getInt("salary")));
			}
			
			session = req.getSession();
			session.setAttribute("empList", empList);
			resp.sendRedirect("showEmployee.jsp");
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			pw.close();
		}
	}
}
