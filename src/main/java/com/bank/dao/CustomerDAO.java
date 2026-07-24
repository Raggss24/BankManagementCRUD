package com.bank.dao;

import java.util.List;

import com.bank.entity.Customer;
import com.bank.util.HibernateUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.OptimisticLockException;

public class CustomerDAO {

    // Create

    public void save(Customer customer) {

        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {

            tx.begin();

            em.persist(customer);

            tx.commit();

            System.out.println("Customer Added Successfully.");

        } catch (Exception e) {

            tx.rollback();

            e.printStackTrace();

        } finally {

            em.close();

        }

    }

    // Pagination

    public List<Customer> getAllCustomers(int page, int size) {

        EntityManager em = HibernateUtil.getEntityManager();

        return em.createNamedQuery("Customer.findAll", Customer.class)

                .setFirstResult((page - 1) * size)

                .setMaxResults(size)

                .getResultList();

    }

    // JPQL

    public Customer getByAccountNumber(long accNo) {

        EntityManager em = HibernateUtil.getEntityManager();

        String jpql =
                "SELECT c FROM Customer c WHERE c.account.accountNumber=:acc";

        return em.createQuery(jpql, Customer.class)

                .setParameter("acc", accNo)

                .getSingleResult();

    }

    // Update

    public void update(Customer customer) {

        EntityManager em = HibernateUtil.getEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {

            tx.begin();

            em.merge(customer);

            tx.commit();

            System.out.println("Updated Successfully.");

        } catch (OptimisticLockException e) {

            tx.rollback();

            System.out.println("Record already modified by another user.");

        } catch (Exception e) {

            tx.rollback();

            e.printStackTrace();

        } finally {

            em.close();

        }

    }

    // Delete

    public void deleteLowBalance() {

        EntityManager em = HibernateUtil.getEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {

            tx.begin();

            int count = em.createNamedQuery("Customer.deleteLowBalance")

                    .executeUpdate();

            tx.commit();

            System.out.println(count + " Records Deleted.");

        } catch (Exception e) {

            tx.rollback();

        } finally {

            em.close();

        }

    }

    // Find by Email

    public List<Customer> findByEmail(String email) {

        EntityManager em = HibernateUtil.getEntityManager();

        return em.createNamedQuery("Customer.findByEmail", Customer.class)

                .setParameter("email", email)

                .getResultList();

    }

}