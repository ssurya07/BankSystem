package com.surya.banksystem;

public class LoginService {

    Customer customer;

    public LoginService(Customer customer) {
        this.customer = customer;
    }

    public boolean login(String username, String password) {

        if(customer.username.equals(username) &&
           customer.password.equals(password)) {
            System.out.println("Login Success ✔️");
            return true;
        } else {
            System.out.println("Login Failed ❌");
            return false;
        }
    }
}