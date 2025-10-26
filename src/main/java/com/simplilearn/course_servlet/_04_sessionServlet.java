package com.simplilearn.course_servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class _04_sessionServlet
 */
@WebServlet("/sessionServlet")
public class _04_sessionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public _04_sessionServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		boolean logout = "true".equals(request.getParameter("logout"));
		
		if (logout) {
			request.getSession(false).invalidate(); // Invalidate the session

		}
		
		String username = (String) request.getSession().getAttribute("username");
		
		Boolean error = (Boolean) request.getAttribute("error");
		
		if (username == null) {
			
			out.println("<html>");
			out.println("<body>");
			out.println("<h1>Session Servlet</h1>");
			out.println("<br>");
			
			if (error != null && error) {
				out.println("<h2 style='color:red;'>Login Failed! Invalid credentials.</h2>");
			}
			
		
			out.println("<form action='sessionServlet' method='post'>");
			out.println("<label for='username'>Username:</label>");
			out.println("<input type='text' id='username' name='username' required><br><br>");
			out.println("<label for='password'>Password:</label>");
			out.println("<input type='password' id='password' name='password' required><br><br>");
			out.println("<input type='submit' value='Login'>");
			out.println("</form>");
			out.println("</body>");
			out.println("</html>");
			
			
		}
		else {
			out.println("<html>");
			out.println("<body>");
			out.println("<h1>Session Servlet</h1>");
			out.println("<br>");
			out.println("<h2>Welcome back, " + username + "!</h2>");
			out.println("<br>");
			out.println("<p>Your session is active.</p>");
			out.println("<p>Current Time: " + new java.util.Date() + "</p>");
			out.println("<br>");
			out.println("<a href='sessionServlet?logout=true'>Logout</a>");
			out.println("</body>");
			out.println("</html>");
			
			
		}
		
		out.close();
		
	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		response.setContentType("text/html");
		
	
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		if (username != null && !username.isEmpty() && password != null && !password.isEmpty() && password.equals("123")) {
			request.getSession().setAttribute("username", username);
			//out.println("<h2>Login Successful!</h2>");
			//out.println("<h2>Welcome, " + username + "!</h2>");
			request.removeAttribute("error");
			
		}
		else {
			//out.println("<h2>Login Failed! Invalid credentials.</h2>");
			//out.println("<a href='sessionServlet'>Try Again</a>");
			request.setAttribute("error", true);
		}
		
	
		System.out.println("Session Servlet executed successfully");
		
		doGet(request, response);
	}

}
