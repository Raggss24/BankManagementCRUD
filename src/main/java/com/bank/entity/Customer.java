package com.bank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Customer")

@NamedQueries({

        @NamedQuery(
                name = "Customer.findAll",
                query = "FROM Customer"
        ),

        @NamedQuery(
                name = "Customer.findByEmail",
                query = "FROM Customer c WHERE c.email=:email"
        ),

        @NamedQuery(
                name = "Customer.deleteLowBalance",
                query = "DELETE FROM Customer c WHERE c.account.balance<100"
        )

})

public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;

    private String name;

    private String email;

    private String phone;

    @Version
    private int version;

    @OneToOne(cascade = CascadeType.ALL)
    private Account account;

    public Customer() {
    }

    public Customer(String name, String email, String phone, Account account) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.account = account;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "\nCustomer ID : " + customerId +
                "\nName : " + name +
                "\nEmail : " + email +
                "\nPhone : " + phone +
                "\nVersion : " + version +
                "\n" + account;
    }
}