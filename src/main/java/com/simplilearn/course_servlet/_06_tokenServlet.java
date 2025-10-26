package com.simplilearn.course_servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class _06_tokenServlet
 */
@WebServlet("/tokenServlet")
public class _06_tokenServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public _06_tokenServlet() {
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
		
		out.println("<html>");
		out.println("<body>");
		out.println("<h1>Token Servlet</h1>");
		out.println("<p>This servlet demonstrates the use of tokens.</p>");
		out.println("<form action='tokenServlet' method='post'>");
		out.println("<label for='token'>Enter Token:</label>");
		out.println("<input type='text' id='token' name='token' required><br><br>");
		out.println("<input type='submit' value='Submit'>");
		out.println("</form>");
		out.println("</body>");
		out.println("</html>");
		out.close();
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		String token = request.getParameter("token");
		
		if (token != null && !token.trim().isEmpty()) {
			out.println("<html>");
			out.println("<body>");
			out.println("<h1>Token Received</h1>");
			out.println("<p>Your token: " + token + "</p>");
			out.println("<br>");
			out.println("<a href='tokenServlet'>Go Back</a>");
			out.println("</body>");
			out.println("</html>");
		} else {
			out.println("<html>");
			out.println("<body>");
			out.println("<h1>Error</h1>");
			out.println("<p>No token provided. Please go back and enter a token.</p>");
			out.println("</body>");
			out.println("</html>");
		}	
		
		
		out.close();
		
		//doGet(request, response);
	}

}
