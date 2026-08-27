/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bank_management_system;


public class Customer 
{
    private String customerId;
    private String name;
    private String phone;
    private String address;
    private String email;
    private String accountNumber;

    public Customer(String customerId, String name, String phone, String address, String email, String accountNumber) 
    {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.email = email;
        this.accountNumber = accountNumber;
    }
    public String getCustomerId() 
    {
        return customerId;
    }
    public String getName() 
    {
        return name;
    }
    public String getPhone()
    {
        return phone;
    }
    public String getAddress() 
    {
        return address;
    }
    public String getEmail()
    {
        return email;
    }
    public String getAccountNumber()
    {
        return accountNumber;
    }
    
    public void setCustomerId(String customerId)
    {
        this.customerId = customerId;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setPhone(String phone)
    {
        this.phone = phone;
    }
    public void setAddress(String address)
    {
        this.address = address;
    }
    public void setEmail(String email) 
    {
        this.email = email;
    }
    public void setAccountNumber(String accountNumber) 
    {
        this.accountNumber = accountNumber;
    }
    
    public String getDetails() 
    {
        StringBuilder details = new StringBuilder();
        details.append("\nCustomer ID: ").append(customerId);
        details.append("\nName: ").append(name);
        details.append("\nPhone: ").append(phone);
        details.append("\nAddress: ").append(address);
        details.append("\nEmail: ").append(email);
        details.append("\nAccount Number: ").append(accountNumber);
        return details.toString();
    }
}
