package com.java.servlets;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.json.JSONObject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/weather")
public class Weather_shower extends HttpServlet {
    private static final String API_KEY = "b8b64a005a7f4ccb9d865053251006";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String city = URLEncoder.encode("New Delhi", StandardCharsets.UTF_8);
        String urlString = "http://api.weatherapi.com/v1/current.json?key=" + API_KEY + "&q=" + city;

        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("User-Agent", "Mozilla/5.0");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);

        try {
            int responseCode = connection.getResponseCode();
            InputStream inputStream = (responseCode == 200) ? connection.getInputStream() : connection.getErrorStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            if (responseCode == 200) {
            	JSONObject jsonObject = new JSONObject(response.toString());
                JSONObject current = jsonObject.getJSONObject("current");
                int temperature = current.getInt("temp_c");
                int feel_like = current.getInt("feelslike_c");
                String conditionText = current.getJSONObject("condition").getString("text");
//                double temperature = current.getDouble("temp_c");
                String iconUrl = "https:" + current.getJSONObject("condition").getString("icon");
                resp.setContentType("text/html");
                resp.setCharacterEncoding("UTF-8");
                resp.getWriter().write("<html><body>" +
                        "<h2>Temperature in New Delhi: " + temperature + "°C</h2>" +
                		"<h2>"+ conditionText+"</h2>"+
                		"<h3> Real Feel: "+ feel_like +"*C</h3>" +
                        "<img src='" + iconUrl + "' alt='Weather icon'>" +
                        "</body></html>");

            } else {
                resp.setStatus(responseCode);
                resp.getWriter().write("<html><body><p>Error: " + response.toString() + "</p></body></html>");
            }
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("<html><body><p>Error: " + e.getMessage() + "</p></body></html>");
        } finally {
            connection.disconnect();
        }
    }

    private String formatJson(String json) {
        return json.replace(",", ",\n").replace("{", "{\n").replace("}", "\n}");
    }
}