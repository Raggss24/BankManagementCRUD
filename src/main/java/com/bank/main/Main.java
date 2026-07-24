package com.bank.main;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.service.CustomerService;

public class Main {

    public static void main(String[] args) {

        CustomerService service = new CustomerService();

        // Create Account

        Account account = new Account();

        account.setAccountNumber(1001);

        account.setAccountType("Savings");

        account.setBalance(5000);

        // Create Customer

        Customer customer = new Customer();

        customer.setName("Guru");

        customer.setEmail("guru@gmail.com");

        customer.setPhone("9876543210");

        customer.setAccount(account);

        // Save

        service.save(customer);

        // Pagination

        System.out.println("----- All Customers -----");

        service.getAllCustomers(1, 5)

                .forEach(System.out::println);

        // JPQL

        System.out.println("----- Search By Account Number -----");

        System.out.println(service.getByAccountNumber(1001));

        // Update

        customer.setPhone("9999999999");

        service.update(customer);

        // Find By Email

        System.out.println("----- Search By Email -----");

        service.findByEmail("guru@gmail.com")

                .forEach(System.out::println);

        // Delete

        service.deleteLowBalance();

    }

}