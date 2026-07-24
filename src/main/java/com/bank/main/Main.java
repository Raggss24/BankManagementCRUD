package com.bank.main;

import java.util.Scanner;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.service.CustomerService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CustomerService service = new CustomerService();

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("      BANK MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Create Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Search by Account Number");
            System.out.println("4. Update Customer");
            System.out.println("5. Delete Accounts (Balance < 100)");
            System.out.println("6. Search Customer by Email");
            System.out.println("7. Exit");
            System.out.print("Enter your choice : ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                Account account = new Account();

                System.out.print("Enter Account Number : ");
                account.setAccountNumber(sc.nextLong());

                sc.nextLine();

                System.out.print("Enter Account Type : ");
                account.setAccountType(sc.nextLine());

                System.out.print("Enter Balance : ");
                account.setBalance(sc.nextDouble());

                sc.nextLine();

                Customer customer = new Customer();

                System.out.print("Enter Customer Name : ");
                customer.setName(sc.nextLine());

                System.out.print("Enter Email : ");
                customer.setEmail(sc.nextLine());

                System.out.print("Enter Phone : ");
                customer.setPhone(sc.nextLine());

                customer.setAccount(account);

                service.save(customer);

                break;

            case 2:

                System.out.print("Enter Page Number : ");
                int page = sc.nextInt();

                System.out.print("Enter Page Size : ");
                int size = sc.nextInt();

                service.getAllCustomers(page, size)
                        .forEach(System.out::println);

                break;

            case 3:

                System.out.print("Enter Account Number : ");
                long acc = sc.nextLong();

                try {
                    System.out.println(service.getByAccountNumber(acc));
                } catch (Exception e) {
                    System.out.println("Customer Not Found.");
                }

                break;

            case 4:

                System.out.print("Enter Account Number : ");
                long accountNo = sc.nextLong();

                Customer updateCustomer;

                try {

                    updateCustomer = service.getByAccountNumber(accountNo);

                    sc.nextLine();

                    System.out.print("Enter New Name : ");
                    updateCustomer.setName(sc.nextLine());

                    System.out.print("Enter New Email : ");
                    updateCustomer.setEmail(sc.nextLine());

                    System.out.print("Enter New Phone : ");
                    updateCustomer.setPhone(sc.nextLine());

                    service.update(updateCustomer);

                } catch (Exception e) {

                    System.out.println("Customer Not Found.");

                }

                break;

            case 5:

                service.deleteLowBalance();

                break;

            case 6:

                sc.nextLine();

                System.out.print("Enter Email : ");

                String email = sc.nextLine();

                service.findByEmail(email)
                        .forEach(System.out::println);

                break;

            case 7:

                System.out.println("Thank You for using Bank Management System.");

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while (choice != 7);

        sc.close();

    }
}