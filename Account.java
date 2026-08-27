package com.mycompany.bank_management_system;

public class Account {
    private String accountNumber;
    private String accountType;
    private double balance;
    private String pin;
    public Account(String accountNumber, String accountType, double balance, String pin) 
    {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.pin = pin;
    }
    public String getAccountNumber() 
    {
        return accountNumber;
    }
    public String getAccountType() 
    {
        return accountType;
    }
    public double getBalance() 
    {
        return balance;
    }
    public String getPin() 
    {
        return pin;
    }
    public void setAccountNumber(String accountNumber) 
    {
        this.accountNumber = accountNumber;
    }
    public void deposit(double amount) 
    {
        balance = balance + amount;
    }
    public boolean withdraw(double amount)
    {
        if (amount <= balance) 
        {
            balance = balance - amount;
            return true;
        }
        return false;
    }
    public String getDetails() 
    {
        StringBuilder details = new StringBuilder();
        details.append("\nAccount Number: ").append(accountNumber);
        details.append("\nAccount Type: ").append(accountType);
        details.append("\nBalance: ").append(balance);
        return details.toString();
    }
}
