package com.mycompany.bank_management_system;

import java.util.ArrayList;
import java.util.regex.Pattern;

public class Bank {

    private ArrayList<Customer> customers;
    private ArrayList<Account> accounts;

    public Bank() {

        customers = new ArrayList<Customer>();
        accounts = new ArrayList<Account>();
    }

    public boolean addCustomer(Customer customer, Account account) 
    {
        if (findCustomer(customer.getCustomerId()) != null) 
        {
            System.out.println("Customer ID already exists.");
            return false;
        }
        if (findAccount(customer.getAccountNumber()) != null) 
        {
            System.out.println("Account number already exists.");
            return false;
        }
        if (!Pattern.matches("\\d{10}",customer.getPhone())) 
        {
            System.out.println("Phone number must contain 10 digits.");
            return false;
        }
        if (!Pattern.matches("\\d{4}",account.getPin())) 
        {
            System.out.println("PIN must contain exactly 4 digits.");
            return false;
        }
        if (account.getBalance() < 0) 
        {
            System.out.println("Opening balance cannot be negative.");
            return false;
        }
        customers.add(customer);
        accounts.add(account);
        return true;
    }

    public Customer findCustomer(String customerId) 
    {
        for (Customer customer : customers) 
        {
            if (customer.getCustomerId().equalsIgnoreCase(customerId))
            {
                return customer;
            }
        }
        return null;
    }

    public Customer findCustomerByAccount(String accountNumber) 
    {
        for (Customer customer : customers) 
        {
            if (customer.getAccountNumber().equals(accountNumber))
            {
                return customer;
            }
        }
        return null;
    }

    public Account findAccount(String accountNumber) 
    {
        for (Account account : accounts) 
        {
            if (account.getAccountNumber().equals(accountNumber))
            {
                return account;
            }
        }
        return null;
    }

    public boolean updateCustomerId(String oldId,String newId) 
    {
        Customer customer = findCustomer(oldId);
        if (customer == null) 
        {
            System.out.println("Customer not found.");
            return false;
        }
        if (findCustomer(newId) != null) 
        {
            System.out.println("New Customer ID already exists.");
            return false;
        }
        customer.setCustomerId(newId);
        return true;
    }

    public boolean updateAccountNumber(String oldAccountNumber,String newAccountNumber) 
    {
        Account account = findAccount(oldAccountNumber);
        if (account == null) 
        {
            System.out.println("Account not found.");
            return false;
        }
        if (findAccount(newAccountNumber) != null) 
        {
            System.out.println("New account number already exists.");
            return false;
        }
        Customer customer = findCustomerByAccount(oldAccountNumber);
        account.setAccountNumber(newAccountNumber);
        if (customer != null) 
        {
            customer.setAccountNumber(newAccountNumber);
        }
        return true;
    }

    public boolean updateName(String customerId,String newName) 
    {
        Customer customer = findCustomer(customerId);
        if (customer == null) 
        {
            System.out.println("Customer not found.");
            return false;
        }
        customer.setName(newName);
        return true;
    }

    public boolean updatePhone(String customerId, String newPhone) {
        Customer customer = findCustomer(customerId);
        if (customer == null)
        {
            System.out.println("Customer not found.");
            return false;
        }

        if (!Pattern.matches("\\d{10}",newPhone)) 
        {
            System.out.println("Phone number must contain 10 digits.");
            return false;
        }
        customer.setPhone(newPhone);
        return true;
    }

    public boolean updateEmail(String customerId,String newEmail) {
        Customer customer = findCustomer(customerId);
        if (customer == null) 
        {
            System.out.println("Customer not found.");
            return false;
        }
        customer.setEmail(newEmail);
        return true;
    }

    public boolean updateAddress(String customerId, String newAddress) 
    {
        Customer customer = findCustomer(customerId);
        if (customer == null) 
        {
            System.out.println("Customer not found.");
            return false;
        }
        customer.setAddress(newAddress);
        return true;
    }

    public boolean deleteCustomer(String customerId) 
    {
        Customer customer = findCustomer(customerId);
        if (customer == null) 
        {
            System.out.println("Customer not found.");
            return false;
        }

        String accountNumber = customer.getAccountNumber();
        customers.remove(customer);
        Account account = findAccount(accountNumber);
        if (account != null)
        {
            accounts.remove(account);
        }
        return true;
    }

    public void showAllCustomers() 
    {
        if (customers.size() == 0) 
        {
            System.out.println("No users available.");
            return;
        }
        System.out.println("\n========== ALL USERS ==========");
        for (Customer customer : customers) 
        {
            System.out.println(customer.getDetails());
            Account account = findAccount(customer.getAccountNumber());
            if (account != null) 
            {
                System.out.println(account.getDetails());
            }
            System.out.println("-------------------------------");
        }
    }

    public Account loginUser(String accountNumber, String pin) {
        Account account = findAccount(accountNumber);
        if (account == null) 
        {
            System.out.println("Account not found.");
            return null;
        }
        if (!account.getPin().equals(pin)) 
        {
            System.out.println("Incorrect PIN.");
            return null;
        }
        return account;
    }

    public boolean deposit(String accountNumber, double amount)
    {
        Account account = findAccount(accountNumber);
        if (account == null) 
        {
            System.out.println("Account not found.");
            return false;
        }
        if (amount <= 0) 
        {
            System.out.println( "Amount must be greater than zero.");
            return false;
        }
        account.deposit(amount);
        return true;
    }

    public boolean withdraw(String accountNumber, double amount) 
    {
        Account account = findAccount(accountNumber);

        if (account == null) 
        {
            System.out.println("Account not found.");
            return false;
        }
        if (amount <= 0) 
        {
            System.out.println("Amount must be greater than zero.");
            return false;
        }
        if (!account.withdraw(amount)) 
        {
            System.out.println( "Insufficient balance.");
            return false;
        }
        return true;
    }
}
