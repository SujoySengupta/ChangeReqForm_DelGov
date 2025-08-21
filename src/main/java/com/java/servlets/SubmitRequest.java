package com.java.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.random.RandomGenerator;

import com.java.connector.DBConnector;
//import com.mysql.cj.Session;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/submitRequest")
public class SubmitRequest extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        String reqBy = (String) session.getAttribute("username");
        
        if (reqBy == null) {
            response.sendRedirect("userLogin.jsp");
            return;
        }
        
		String projName = request.getParameter("projName");
		long timestamp = System.currentTimeMillis();
		int randomNum = new Random().nextInt(1000);
		int changeReq = (int) (timestamp % 1000000000) + randomNum;	
		String dateReq = request.getParameter("dateReq");
		String description = request.getParameter("description");
		String reason = request.getParameter("reason");
		String impactAna = request.getParameter("impactAna");
		String techDetail = request.getParameter("techDetail");
		String resReq = request.getParameter("resReq");

		try (Connection conn = DriverManager.getConnection(DBConnector.getURL(), DBConnector.getUser(),
				DBConnector.getPassword())) {
			String sql = "INSERT INTO change_request_form (projName, changeReq, reqBy, dateReq, description, reason, impactAna, techDetail, resReq) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, projName);
			stmt.setInt(2, changeReq);
			stmt.setString(3, reqBy);
			stmt.setString(4, (dateReq));
			stmt.setString(5, description);
			stmt.setString(6, reason);
			stmt.setString(7, impactAna);
			stmt.setString(8, techDetail);
			stmt.setString(9, resReq);
			stmt.executeUpdate();
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.println("<html><body>");
		    out.println("<p>Change request has been submitted successfully.</p>");
		    out.println("Your Request Number is: "+changeReq+"");
		    out.println("<script>setTimeout(function(){ window.location.href = 'userLogin.jsp'; }, 5000);</script>");
		    out.println("</body></html>");

		} catch (SQLException e) {
			response.getWriter().println("Error: " + e.getMessage());
		} 
	}

}
