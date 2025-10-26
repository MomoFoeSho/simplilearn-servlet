package com.simplilearn.course_servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.User;

/**
 * Servlet implementation class _07_dbServlet
 */
@WebServlet("/dbServlet")
public class _07_dbServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public _07_dbServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		PrintWriter out = response.getWriter();
		
		boolean show = "true".equals(request.getParameter("show"));
		
		out.println("<html>");
		out.println("<body>");
		out.println("<h1>Database Connection</h1>");
		out.println("<br>");
		
		if (show) {
			List<User> users = this.loadUsers();
			
			out.println("<table border='1'>");
			out.println("<tr>");
			out.println("<th>ID</th>");
			out.println("<th>Name</th>");
			out.println("<th>Username</th>");
			out.println("<th>Date of Birth</th>");
			out.println("<th>Status</th>");
			out.println("</tr>");
			
			for (User user : users) {
				out.println("<tr>");
				out.println("<td>" + user.getIdUser() + "</td>");
				out.println("<td>" + user.getFirstName() + " " + user.getLastName() + "</td>");
				out.println("<td>" + user.getUsername() + "</td>");
				out.println("<td>" + user.getDateOfBirth() + "</td>");
				out.println("<td>" + user.getStatus() + "</td>");
				out.println("</tr>");
			}
			
			out.println("</table>");
			out.println("<br>");
			out.println("<a href='dbServlet'>Hide Users</a>");
		}
		
		else {
			out.println("<p>Users are hidden.</p>");
			out.println("<a href='dbServlet?show=true'>Show Users</a>");
		}
		out.println("</body>");
		out.println("</html>");	
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

	List<User> loadUsers() {


		String url = "jdbc:mysql://localhost:3306/db_connect";
		String dbUsername = "root";
		String dbPassword = "D0u81357r@!n";


		List<User> users = new ArrayList<>();

		String sql = "SELECT * FROM USERS";


		System.out.println("SQL Query: " + sql);

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
					Statement stmt = con.createStatement();
					ResultSet rs = stmt.executeQuery(sql)) {

				while (rs.next()) {

					User user = new User();

					user.setIdUser(rs.getInt("ID_USER"));
					user.setFirstName(rs.getString("FIRST_NAME"));
					user.setLastName(rs.getString("LAST_NAME"));
					user.setUsername(rs.getString("USERNAME"));
					user.setPassword(rs.getString("PASSWORD"));
					user.setDateOfBirth(rs.getDate("BIRTH"));
					user.setStatus(rs.getString("STATUS"));

					users.add(user);

				}

			}	
			catch (SQLException e) {

				e.printStackTrace();

			}
		}	

		catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("JDBC Driver not found!");
			e.printStackTrace();

		}

		return users;
	}

}	


