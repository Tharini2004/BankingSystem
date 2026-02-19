package com.tnsif.application;

import java.util.List;
import java.util.Scanner;

import com.tnsif.entities.Account;
import com.tnsif.entities.Beneficiary;
import com.tnsif.entities.Customer;
import com.tnsif.entities.Transaction;
import com.tnsif.services.BankingService;
import com.tnsif.services.BankingServiceImpl;

public class BankingSystemApp {
    public static void main(String[] args) {
        BankingService bankingService = new BankingServiceImpl();
        int accountID, customerID, beneficiaryID, ch;
        String type, name, accountNumber, bankDetails, address, contact;
        double balance, amount;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\n========== Banking System ==========");
            System.out.println("1.  Add Customer");
            System.out.println("2.  Add Account");
            System.out.println("3.  Add Beneficiary");
            System.out.println("4.  Add Transaction");
            System.out.println("5.  Find Customer by Id");
            System.out.println("6.  List all Accounts of specific Customer");
            System.out.println("7.  List all Transactions of specific Account");
            System.out.println("8.  List all Beneficiaries of specific Customer");
            System.out.println("9.  List all Accounts");
            System.out.println("10. Exit");
            System.out.print("Enter your choice : ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("\n--- Add Customer ---");
                    System.out.print("Customer Id : ");
                    customerID = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name : ");
                    name = sc.nextLine();
                    System.out.print("Address : ");
                    address = sc.nextLine();
                    System.out.print("Contact No. : ");
                    contact = sc.nextLine();
                    Customer c = new Customer(customerID, name, address, contact);
                    bankingService.addCustomer(c);
                    break;

                case 2:
                    System.out.println("\n--- Add Account ---");
                    System.out.print("Account Id : ");
                    accountID = sc.nextInt();
                    System.out.print("Customer Id : ");
                    customerID = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Account Type (Saving/Current) : ");
                    type = sc.nextLine();
                    System.out.print("Balance : ");
                    balance = sc.nextDouble();
                    Account acc = new Account(accountID, customerID, type, balance);
                    bankingService.addAccount(acc);
                    break;

                case 3:
                    System.out.println("\n--- Add Beneficiary ---");
                    System.out.print("Customer Id : ");
                    customerID = sc.nextInt();
                    System.out.print("Beneficiary Id : ");
                    beneficiaryID = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Beneficiary Name : ");
                    name = sc.nextLine();
                    System.out.print("Beneficiary Account No. : ");
                    accountNumber = sc.nextLine();
                    System.out.print("Beneficiary Bank Details : ");
                    bankDetails = sc.nextLine();
                    Beneficiary b = new Beneficiary(beneficiaryID, customerID, name, accountNumber, bankDetails);
                    bankingService.addBeneficiary(b);
                    break;

                case 4:
                    System.out.println("\n--- Add Transaction ---");
                    System.out.print("Account Id : ");
                    accountID = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Type (Deposit/Withdrawal) : ");
                    type = sc.nextLine();
                    System.out.print("Amount : ");
                    amount = sc.nextDouble();
                    Transaction t = new Transaction(accountID, type, amount);
                    bankingService.addTransaction(t);
                    break;

                case 5:
                    System.out.println("\n--- Find Customer by Id ---");
                    System.out.println("All Customers:");
                    for (Customer customer : bankingService.getAllCustomers()) {
                        System.out.println("  Customer ID: " + customer.getCustomerID() + ", Name: " + customer.getName());
                    }
                    System.out.print("Enter Customer Id : ");
                    customerID = sc.nextInt();
                    Customer foundCustomer = bankingService.findCustomerById(customerID);
                    if (foundCustomer != null) {
                        System.out.println("Customer Found --> " + foundCustomer.toString());
                    } else {
                        System.out.println("Customer not found with ID: " + customerID);
                    }
                    break;

                case 6:
                    System.out.println("\n--- Accounts of a Customer ---");
                    System.out.print("Enter Customer Id : ");
                    customerID = sc.nextInt();
                    List<Account> customerAccounts = bankingService.getAccountsByCustomerId(customerID);
                    System.out.println("Accounts for Customer ID: " + customerID);
                    if (customerAccounts.isEmpty()) {
                        System.out.println("  No accounts found.");
                    } else {
                        for (Account account : customerAccounts) {
                            System.out.println("  Account ID: " + account.getAccountID() +
                                    ", Type: " + account.getType() +
                                    ", Balance: " + account.getBalance());
                        }
                    }
                    break;

                case 7:
                    System.out.println("\n--- Transactions of an Account ---");
                    System.out.print("Enter Account Id : ");
                    accountID = sc.nextInt();
                    List<Transaction> accountTransactions = bankingService.getTransactionsByAccountId(accountID);
                    System.out.println("Transactions for Account ID: " + accountID);
                    if (accountTransactions.isEmpty()) {
                        System.out.println("  No transactions found.");
                    } else {
                        for (Transaction transaction : accountTransactions) {
                            System.out.println("  Transaction ID: " + transaction.getTransactionID() +
                                    ", Type: " + transaction.getType() +
                                    ", Amount: " + transaction.getAmount() +
                                    ", Timestamp: " + transaction.getTimestamp());
                        }
                    }
                    break;

                case 8:
                    System.out.println("\n--- Beneficiaries of a Customer ---");
                    System.out.println("All Beneficiaries:");
                    for (Beneficiary beneficiary : bankingService.getAllBeneficiaries()) {
                        System.out.println("  Beneficiary ID: " + beneficiary.getBeneficiaryID() + ", Name: " + beneficiary.getName());
                    }
                    System.out.println("-------------------------------------");
                    System.out.print("Enter Customer Id : ");
                    customerID = sc.nextInt();
                    List<Beneficiary> customerBeneficiaries = bankingService.getBeneficiariesByCustomerId(customerID);
                    System.out.println("Beneficiaries for Customer ID: " + customerID);
                    if (customerBeneficiaries.isEmpty()) {
                        System.out.println("  No beneficiaries found.");
                    } else {
                        for (Beneficiary beneficiary : customerBeneficiaries) {
                            System.out.println("  Beneficiary ID: " + beneficiary.getBeneficiaryID() +
                                    ", Name: " + beneficiary.getName() +
                                    ", Account No: " + beneficiary.getAccountNumber() +
                                    ", Bank: " + beneficiary.getBankDetails());
                        }
                    }
                    break;

                case 9:
                    System.out.println("\n--- All Accounts ---");
                    if (bankingService.getAllAccounts().isEmpty()) {
                        System.out.println("  No accounts found.");
                    } else {
                        for (Account account : bankingService.getAllAccounts()) {
                            System.out.println("  Account ID: " + account.getAccountID() +
                                    ", Customer ID: " + account.getCustomerID() +
                                    ", Type: " + account.getType() +
                                    ", Balance: " + account.getBalance());
                        }
                    }
                    break;

                case 10:
                    System.out.println("Thank you for using the Banking System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1-10.");
            }

        } while (ch != 10);

        sc.close();
    }
}
