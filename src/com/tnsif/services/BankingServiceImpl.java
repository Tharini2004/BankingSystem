package com.tnsif.services;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.tnsif.entities.Account;
import com.tnsif.entities.Beneficiary;
import com.tnsif.entities.Customer;
import com.tnsif.entities.Transaction;

public class BankingServiceImpl implements BankingService {

    private Map<Integer, Customer> customers = new HashMap<>();
    private Map<Integer, Account> accounts = new HashMap<>();
    private Map<Integer, Transaction> transactions = new HashMap<>();
    private Map<Integer, Beneficiary> beneficiaries = new HashMap<>();

    @Override
    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerID(), customer);
        System.out.println("Customer added successfully: " + customer.getName());
    }

    @Override
    public void addAccount(Account account) {
        accounts.put(account.getAccountID(), account);
        System.out.println("Account added successfully. Account ID: " + account.getAccountID());
    }

    @Override
    public void addTransaction(Transaction transaction) {
        // Store transaction
        transactions.put(transaction.getTransactionID(), transaction);

        // Update account balance based on transaction type
        Account account = accounts.get(transaction.getAccountID());
        if (account != null) {
            if (transaction.getType().equalsIgnoreCase("Deposit")) {
                account.setBalance(account.getBalance() + transaction.getAmount());
                System.out.println("Deposit successful. New Balance: " + account.getBalance());
            } else if (transaction.getType().equalsIgnoreCase("Withdrawal")) {
                if (account.getBalance() >= transaction.getAmount()) {
                    account.setBalance(account.getBalance() - transaction.getAmount());
                    System.out.println("Withdrawal successful. New Balance: " + account.getBalance());
                } else {
                    System.out.println("Insufficient balance! Current Balance: " + account.getBalance());
                }
            } else {
                System.out.println("Unknown transaction type: " + transaction.getType());
            }
        } else {
            System.out.println("Account not found for ID: " + transaction.getAccountID());
        }
    }

    @Override
    public void addBeneficiary(Beneficiary beneficiary) {
        beneficiaries.put(beneficiary.getBeneficiaryID(), beneficiary);
        System.out.println("Beneficiary added successfully: " + beneficiary.getName());
    }

    @Override
    public Customer findCustomerById(int id) {
        return customers.get(id);
    }

    @Override
    public Account findAccountById(int id) {
        return accounts.get(id);
    }

    @Override
    public Transaction findTransactionById(int id) {
        return transactions.get(id);
    }

    @Override
    public Beneficiary findBeneficiaryById(int id) {
        return beneficiaries.get(id);
    }

    @Override
    public List<Account> getAccountsByCustomerId(int customerId) {
        List<Account> result = new ArrayList<>();
        for (Account account : accounts.values()) {
            if (account.getCustomerID() == customerId) {
                result.add(account);
            }
        }
        return result;
    }

    @Override
    public List<Transaction> getTransactionsByAccountId(int accountId) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction transaction : transactions.values()) {
            if (transaction.getAccountID() == accountId) {
                result.add(transaction);
            }
        }
        return result;
    }

    @Override
    public List<Beneficiary> getBeneficiariesByCustomerId(int customerId) {
        List<Beneficiary> result = new ArrayList<>();
        for (Beneficiary beneficiary : beneficiaries.values()) {
            if (beneficiary.getCustomerID() == customerId) {
                result.add(beneficiary);
            }
        }
        return result;
    }

    @Override
    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    @Override
    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }

    @Override
    public Collection<Transaction> getAllTransactions() {
        return transactions.values();
    }

    @Override
    public Collection<Beneficiary> getAllBeneficiaries() {
        return beneficiaries.values();
    }
}
