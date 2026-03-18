package com.example.shaurya.BankingSystem.Entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Account {
    private int account_id;
    private String customer_name;
    private double balance;
    private int userid;

    public Account(int userid, double balance, String customer_name) {
        this.userid = userid;
        this.balance = balance;
        this.customer_name = customer_name;
    }

    public Account() {

    }
}
