package com.busiedbog.exercise_37_5.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import java.util.Date;

/**
 *
 * @busiedbog
 * Exercise 37.5
 * (Calculate loan)
 * 
 * Instructions:
 * Write an HTML form that prompts the user to enter loan amount,
 * interest rate, and number of years, as shown in Figure 37.28a. Clicking the
 * Compute Loan button invokes a servlet to compute and display the monthly and
 * total loan payments, as shown in Figure 37.28b. Use the Loan class given in
 * Listing 10.2, Loan.java, to compute the monthly and total payments.
 * 
 */

@Path("jakartaee11")
public class JakartaEE11Resource {
    
    @GET
    public Response ping(){
        return Response
                .ok("ping Jakarta EE")
                .build();
    }

    public class Loan {
        private double annualInterestRate;
        private int numberOfYears;
        private double loanAmount;
        private Date loanDate;

        public Loan() {
            this(5.0, 5, 100000.0);
        }

        /** Construct a loan with specified annual interest rate, number of years, and loan amount */
        public Loan(double annualInterestRate, int numberOfYears, double loanAmount) {
            this.annualInterestRate = annualInterestRate;
            this.numberOfYears = numberOfYears;
            this.loanAmount = loanAmount;
            this.loanDate = new Date();
        }

        public double getAnnualInterestRate() {
            return annualInterestRate;
        }

        public void setAnnualInterestRate(double annualInterestRate) {
            this.annualInterestRate = annualInterestRate;
        }

        public int getNumberOfYears() {
            return numberOfYears;
        }

        public void setNumberOfYears(int numberOfYears) {
            this.numberOfYears = numberOfYears;
        }

        public double getLoanAmount() {
            return loanAmount;
        }

        public void setLoanAmount(double loanAmount) {
            this.loanAmount = loanAmount;
        }

        /** Find monthly payment */
        public double getMonthlyPayment() {
            double monthlyInterestRate = annualInterestRate / 1200;
            double monthlyPayment = loanAmount * monthlyInterestRate /
                    (1 - (1 / Math.pow(1 + monthlyInterestRate, numberOfYears * 12)));
            return monthlyPayment;
        }

        /** Find total payment */
        public double getTotalPayment() {
            return getMonthlyPayment() * numberOfYears * 12;
        }

        public Date getLoanDate() {
            return loanDate;
        }
    }
}

