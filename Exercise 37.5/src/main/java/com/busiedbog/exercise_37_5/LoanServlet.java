package com.busiedbog.exercise_37_5;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LoanServlet")
public class LoanServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\">");
            out.println("""
                        <head>
                                <title>Calculate Loan</title>
                                <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
                            </head>""");
            out.println("<body>");
            
            try {
                double loanAmount = Double.parseDouble(request.getParameter("loanAmount"));
                double annualInterestRate = Double.parseDouble(request.getParameter("annualInterestRate"));
                int numberOfYears = Integer.parseInt(request.getParameter("numberOfYears"));
            
                Loan loan = new Loan(annualInterestRate, numberOfYears, loanAmount);
                
                out.println("<h2>Loan Payment Summary</h2>");
                out.printf("<p><strong>Loan Amount:</strong> $%.2f</p>%n", loan.getLoanAmount());
                out.printf("<p><strong>Annual Interest Rate</strong> %.2f%%</p>%n", loan.getAnnualInterestRate());
                out.printf("<p><strong>Number of Years:</strong> %d</p>%n", loan.getNumberOfYears());
                out.printf("<p><strong>Monthly Payment:</strong> $%.2f</p>%n", loan.getMonthlyPayment());
                out.printf("<p><strong>Total Payment:</strong> $%.2f</p>%n", loan.getTotalPayment());
            } catch (NumberFormatException e) {
                out.println("<p style=\"color:red;\"> Please enter valid number values.</p>");
            }
            
            out.println("<br><a href=\"index.html\">Calculate Again</a>");
            out.println("</body>");
            out.println("</html>");
            
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
