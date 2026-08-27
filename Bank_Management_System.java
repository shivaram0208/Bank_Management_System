package com.mycompany.bank_management_system;

import java.util.Scanner;

public class Bank_Management_System {
    
    private static Scanner scanner = new Scanner(System.in);

    private static Admin admin = new Admin("admin", "1234");

    private static Bank bank = new Bank();

    public static void main(String[] args) 
    {
        int choice;
        do {
            System.out.println("\n==============================");
            System.out.println("   BANKING MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Bank Admin");
            System.out.println("2. Bank User");
            System.out.println("3. Exit");
            choice = readInt("Enter your choice: ");
            switch (choice) 
            {
                case 1:
                    adminLogin();
                    break;
                    
                case 2:
                    userLogin();
                    break;

                case 3:
                    System.out.println( "Thank you!");
                    break;

                default:
                    System.out.println( "Invalid choice.");
            }

        } while (choice != 3);

        scanner.close();
    }

    private static void adminLogin()
    {
        System.out.println( "\n----- ADMIN LOGIN -----");

        String username = readLine("Username: ");

        String password = readLine("Password: ");

        if(admin.login(username, password)) 
        {
            System.out.println( "Login successful.");
            adminMenu();

        } 
        else 
        {
            System.out.println( "Invalid username or password.");
        }
    }

    private static void adminMenu()
    {
        int choice;
        do {
            System.out.println( "\n--------- ADMIN MENU ---------");
            System.out.println("1. Add User");
            System.out.println("2. View User");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. View All Users");
            System.out.println("6. Logout");
            choice = readInt("Enter your choice: ");
            switch (choice) 
            {

                case 1:
                    addUser();
                    break;

                case 2:
                    viewUser();
                    break;

                case 3:
                    updateUser();
                    break;

                case 4:
                    deleteUser();
                    break;

                case 5:
                    bank.showAllCustomers();
                    break;

                case 6:
                    System.out.println(
                            "Admin logged out.");
                    break;

                default:
                    System.out.println(
                            "Invalid choice.");
            }
        } while (choice != 6);
    }

    private static void addUser()
    {

        System.out.println( "\n--------- ADD USER ---------");
        System.out.println( "\nEnter Customer Details");
        String customerId = readLine("Customer ID: ");
        String name = readLine("Name: ");
        String phone = readLine("Phone Number: ");
        String address = readLine("Address: ");
        String email = readLine("Email: ");
        
        System.out.println("\nEnter Account Details");
        String accountNumber = readLine("Account Number: ");
        String accountType = readLine("Account Type: ");
        double balance = readDouble("Opening Balance: ");
        String pin = readLine("4 Digit PIN: ");
        
        Customer customer = new Customer(customerId, name, phone, address, email, accountNumber);
        Account account = new Account(accountNumber, accountType, balance, pin);
        boolean result = bank.addCustomer(customer, account);
        if (result) 
        {
            System.out.println("\nUser and Account added successfully.");
        }
    }

    private static void viewUser() {

        System.out.println( "\n--------- VIEW USER ---------");
        String customerId = readLine("Enter Customer ID: ");
        Customer customer = bank.findCustomer(customerId);
        if (customer == null) 
        {
            System.out.println("User not found.");
            return;
        }
        System.out.println("\n========== USER DETAILS ==========");
        System.out.println(customer.getDetails());

        Account account = bank.findAccount(customer.getAccountNumber());

        if (account != null)
        {
            System.out.println( account.getDetails());
        }
        System.out.println( "==================================");
    }

    private static void updateUser() {
        System.out.println( "\n--------- UPDATE USER ---------");

        String customerId = readLine("Enter Customer ID: ");

        Customer customer = bank.findCustomer(customerId);

        if (customer == null) 
        {
            System.out.println("User not found.");
            return;
        }
        int choice;
        do {
            System.out.println("\nWhat do you want to update?");
            System.out.println("1. Customer ID");
            System.out.println("2. Account Number");
            System.out.println("3. Name");
            System.out.println("4. Phone Number");
            System.out.println("5. Email");
            System.out.println("6. Address");
            System.out.println("7. Exit Update");
            choice = readInt("Enter your choice: ");
            switch (choice) 
            {
                case 1:
                    String newCustomerId = readLine("Enter new Customer ID: ");
                    bank.updateCustomerId(customerId, newCustomerId);
                    break;

                case 2:

                    String newAccountNumber = readLine("Enter new Account Number: ");
                    bank.updateAccountNumber( customer.getAccountNumber(), newAccountNumber);
                    break;

                case 3:

                    String newName = readLine("Enter new Name: ");
                    bank.updateName(customerId, newName);
                    break;

                case 4:

                    String newPhone = readLine("Enter new Phone Number: ");
                    bank.updatePhone(customerId, newPhone);

                    break;

                case 5:

                    String newEmail =
                            readLine(
                                    "Enter new Email: ");

                    bank.updateEmail(
                            customerId,
                            newEmail);

                    break;

                case 6:

                    String newAddress =
                            readLine(
                                    "Enter new Address: ");

                    bank.updateAddress(
                            customerId,
                            newAddress);

                    break;

                case 7:

                    System.out.println(
                            "Update completed.");

                    break;

                default:

                    System.out.println(
                            "Invalid choice.");
            }

        } while (choice != 7);
    }

    // =====================================================
    // DELETE USER
    // =====================================================

    private static void deleteUser() {

        System.out.println(
                "\n--------- DELETE USER ---------");

        String customerId =
                readLine("Enter Customer ID: ");

        boolean result =
                bank.deleteCustomer(customerId);

        if (result) {

            System.out.println(
                    "User deleted successfully.");
        }
    }

    // =====================================================
    // USER LOGIN
    // =====================================================

    private static void userLogin() {

        System.out.println(
                "\n--------- USER LOGIN ---------");

        String accountNumber =
                readLine("Account Number: ");

        String pin =
                readLine("PIN: ");

        Account account =
                bank.loginUser(
                        accountNumber,
                        pin);

        if (account != null) {

            System.out.println(
                    "Login successful.");

            userMenu(accountNumber);
        }
    }

    // =====================================================
    // USER MENU
    // =====================================================

    private static void userMenu(
            String accountNumber) {

        int choice;

        do {

            System.out.println(
                    "\n--------- USER MENU ---------");

            System.out.println(
                    "1. Check Balance");

            System.out.println(
                    "2. Deposit");

            System.out.println(
                    "3. Withdraw");

            System.out.println(
                    "4. View My Details");

            System.out.println(
                    "5. Logout");

            choice = readInt(
                    "Enter your choice: ");

            switch (choice) {

                case 1:
                    showBalance(accountNumber);
                    break;

                case 2:

                    double deposit =
                            readDouble(
                                    "Enter deposit amount: ");

                    if (bank.deposit(
                            accountNumber,
                            deposit)) {

                        System.out.println(
                                "Deposit successful.");

                        showBalance(accountNumber);
                    }

                    break;

                case 3:

                    double withdraw =
                            readDouble(
                                    "Enter withdrawal amount: ");

                    if (bank.withdraw(
                            accountNumber,
                            withdraw)) {

                        System.out.println(
                                "Withdrawal successful.");

                        showBalance(accountNumber);
                    }

                    break;

                case 4:
                    showMyDetails(accountNumber);
                    break;

                case 5:
                    System.out.println(
                            "User logged out.");
                    break;

                default:
                    System.out.println(
                            "Invalid choice.");
            }

        } while (choice != 5);
    }

    // =====================================================
    // CHECK BALANCE
    // =====================================================

    private static void showBalance(
            String accountNumber) {

        Account account =
                bank.findAccount(accountNumber);

        if (account != null) {

            System.out.println(
                    "\nCurrent Balance: "
                    + account.getBalance());
        }
    }

    // =====================================================
    // VIEW MY DETAILS
    // =====================================================

    private static void showMyDetails(
            String accountNumber) {

        Customer customer =
                bank.findCustomerByAccount(
                        accountNumber);

        Account account =
                bank.findAccount(accountNumber);

        System.out.println(
                "\n========== MY DETAILS ==========");

        if (customer != null) {

            System.out.println(
                    customer.getDetails());
        }

        if (account != null) {

            System.out.println(
                    account.getDetails());
        }

        System.out.println("================================");
    }

    // =====================================================
    // INPUT METHODS
    // =====================================================

    private static String readLine(
            String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

    private static int readInt(
            String message) {

        while (true) {

            try {

                return Integer.parseInt(
                        readLine(message));

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number.");
            }
        }
    }

    private static double readDouble(
            String message) {

        while (true) {

            try {

                return Double.parseDouble(
                        readLine(message));

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid amount.");
            }
        }
    }
}

