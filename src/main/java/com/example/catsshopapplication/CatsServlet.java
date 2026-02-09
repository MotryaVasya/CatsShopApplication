package com.example.catsshopapplication;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Cats;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "catsServlet", value = "/cats")
public class CatsServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String url = "jdbc:mysql://localhost:3306/catsshopdb";
        String user = "root";
        String pas = "";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, pas);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM cats");
            List<Cats> catsFromDb = new ArrayList<>();
            while (rs.next()) {
                System.out.println(rs.getInt("cat_id"));
                catsFromDb.add(new Cats(
                        rs.getInt("cat_id"),
                        rs.getString("name"),
                        rs.getString("breed"),
                        rs.getInt("age_months"),
                        rs.getString("gender"),
                        rs.getString("status"),
                        rs.getString("health_info"),
                        rs.getString("photo_url"),
                        rs.getDate("created_at")
                ));
            }
            request.setAttribute("cats", catsFromDb);
            conn.close();
            stmt.close();
            rs.close();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        RequestDispatcher dispatcher = request.getRequestDispatcher("/cats.jsp");
        dispatcher.forward(request, response);
    }
}
