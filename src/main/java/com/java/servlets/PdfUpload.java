package com.java.servlets;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Random;

import com.java.connector.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/pdfupload")
@MultipartConfig(maxFileSize = 16177215)
public class PdfUpload extends HttpServlet {
	private static final long serialVersionUID = -5140519500292976115L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		HttpSession session = request.getSession();
        String reqBy = (String) session.getAttribute("username");
        InputStream inputStream = null;
        Part filePart = request.getPart("pdfFile");

        if (filePart != null) {
            inputStream = filePart.getInputStream();
        }
        long timestamp = System.currentTimeMillis();
		int randomNum = new Random().nextInt(1000);
		int changeReq = (int) (timestamp % 1000000000) + randomNum;

        try (Connection conn = DriverManager
        		.getConnection(DBConnector.getURL(), DBConnector.getUser(), DBConnector.getPassword());
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO change_request_form ( reqBy, pdfData, changeReq) VALUES (?, ?, ?)")) {

            stmt.setString(1, reqBy);
            stmt.setBlob(2, inputStream);
            stmt.setInt(3, changeReq);
            stmt.executeUpdate();
            
            request.setAttribute("message", "Change request has been submitted successfully.");
            request.setAttribute("nextPage", "userLogin.jsp");
            RequestDispatcher dispatcher = request.getRequestDispatcher("Conformation.jsp");
            dispatcher.forward(request, response);

        } catch (SQLException ex) {
            ex.printStackTrace();
            request.setAttribute("errorMessage", "File upload failed due to a server error.");
            request.setAttribute("nextPage", "userLogin.jsp");
            RequestDispatcher dispatcher = request.getRequestDispatcher("Changereq.jsp");
            dispatcher.forward(request, response);
        }
    }
}