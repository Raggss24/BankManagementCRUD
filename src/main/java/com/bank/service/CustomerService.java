package com.bank.service;

import java.util.List;

import com.bank.dao.CustomerDAO;
import com.bank.entity.Customer;

public class CustomerService {

    CustomerDAO dao = new CustomerDAO();

    public void save(Customer customer) {
        dao.save(customer);
    }

    public List<Customer> getAllCustomers(int page, int size) {
        return dao.getAllCustomers(page, size);
    }

    public Customer getByAccountNumber(long accNo) {
        return dao.getByAccountNumber(accNo);
    }

    public void update(Customer customer) {
        dao.update(customer);
    }

    public void deleteLowBalance() {
        dao.deleteLowBalance();
    }

    public List<Customer> findByEmail(String email) {
        return dao.findByEmail(email);
    }

}