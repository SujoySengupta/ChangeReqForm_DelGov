package com.java.servlets;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.java.connector.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DownloadServlet")
public class AdminDownPDF extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int fileId = Integer.parseInt(request.getParameter("id"));

        try (Connection conn = DriverManager
                .getConnection(DBConnector.getURL(), DBConnector.getUser(), DBConnector.getPassword());
             PreparedStatement stmt = conn.prepareStatement("SELECT reqBy, pdfData, projName FROM change_request_form WHERE changeReq = ?")) {

            stmt.setInt(1, fileId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                response.reset();
                response.setContentType("application/pdf");
                String fileName = rs.getString("projName").replaceAll("\\s+", "_") + "_" + fileId + ".pdf";
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
                InputStream inputStream = rs.getBinaryStream("pdfData");
                if (inputStream == null) {
                    response.getWriter().println("No PDF file found");
                    return;
                }
                try (OutputStream outputStream = response.getOutputStream()) {
                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    while ((bytesRead = inputStream.read(buffer)) != -1) {
                        outputStream.write(buffer, 0, bytesRead);
                    }
                    outputStream.flush();
                }
            } else {
                response.getWriter().println("File not found");
            }
        } catch (SQLException ex) {
            response.getWriter().println("Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
