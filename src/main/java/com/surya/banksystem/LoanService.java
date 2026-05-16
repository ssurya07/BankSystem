package com.surya.banksystem;

public class LoanService {

    public void applyLoan(double salary) {

        if(salary >= 20000) {
            System.out.println("Loan Approved ✔️");
        } else {
            System.out.println("Loan Rejected ❌");
        }
    }
}