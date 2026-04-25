package com.apidemo.apidemo.controller;

import com.apidemo.apidemo.config.ResourceNotFound;

public class BankAccount{
    private double sal;

    public BankAccount(double sal){
        this.sal=sal;
    }
}
 public void withdraw(double amount) throws ResourceNotFound{
    if (amount > sal) {
        System.out.println("ammount not found"+amount);
    }else{
        sal -= amount;
        System.out.println("Withdrawal successful. Remaining balance"+sal);
    }
 }