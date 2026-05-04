package com.healthapp;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class HealthServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        double heightCm = Double.parseDouble(request.getParameter("height")); 
        double weight = Double.parseDouble(request.getParameter("weight"));   
        double heightMeter = heightCm / 100;
        double bmi = 0;
        if (heightMeter > 0) {
            bmi = weight / (heightMeter * heightMeter);
        }
        String status;
        String dietPlan = "";
        String workoutPlan = "";
        if (bmi < 18.5) {
            status = "Underweight";
            dietPlan = "Eat calorie-rich foods like nuts, dried fruits, lean meats, and whole grains. Include smoothies and protein shakes.";
            workoutPlan = "Focus on strength training with moderate weights. Avoid excessive cardio.";
        } else if (bmi < 25) {
            status = "Normal";
            dietPlan = "Maintain a balanced diet with fruits, vegetables, lean protein, and whole grains.";
            workoutPlan = "Combine cardio and strength training 3-5 times a week to stay fit.";
        } else if (bmi < 30) {
            status = "Overweight";
            dietPlan = "Reduce sugar and refined carbs. Eat more vegetables, lean protein, and fiber-rich foods.";
            workoutPlan = "Cardio 30-45 minutes daily, plus strength training 2-3 times a week.";
        } else {
            status = "Obese";
            dietPlan = "Follow a calorie-controlled diet, focus on vegetables, lean protein, and avoid fried foods.";
            workoutPlan = "Start with low-impact cardio (walking, swimming). Gradually add strength training under supervision.";
        }
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Health Report</title>");
        out.println("<link rel='stylesheet' href='styles.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='report-container'>");
        out.println("<h1>Health Report & Fitness Plan</h1>");
        out.println("<table class='report-table'>");
        out.println("<tr><th>Name</th><td>" + name + "</td></tr>");
        out.println("<tr><th>Age</th><td>" + age + "</td></tr>");
        out.println("<tr><th>Height (cm)</th><td>" + heightCm + "</td></tr>");
        out.println("<tr><th>Weight (kg)</th><td>" + weight + "</td></tr>");
        out.println("<tr><th>BMI</th><td>" + String.format("%.2f", bmi) + "</td></tr>");
        out.println("<tr><th>Health Status</th><td>" + status + "</td></tr>");
        out.println("</table>");
        out.println("<h2>Diet Plan</h2>");
        out.println("<p>" + dietPlan + "</p>");
        out.println("<h2>Workout Suggestion</h2>");
        out.println("<p>" + workoutPlan + "</p>");
        out.println("<br><a href='index.html' class='back-btn'>Back</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
} 