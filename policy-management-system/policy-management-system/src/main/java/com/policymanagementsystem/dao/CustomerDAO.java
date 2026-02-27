package com.policymanagementsystem.dao;




import javax.persistence.EntityManager;
import javax.persistence.NoResultException;

import org.springframework.stereotype.Repository;

import com.policymanagementsystem.entity.Customer;
import com.policymanagementsystem.util.JPAUtil;

@Repository
public class CustomerDAO {

   
    public void saveCustomer(Customer customer) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(customer);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    public Customer findByEmail(String email) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Customer c WHERE c.email = :email",
                    Customer.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
    
    public Customer findByNameAndPassword(String customerName, String password) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Customer c WHERE c.customerName = :name AND c.password = :pwd",
                    Customer.class)
                    .setParameter("name", customerName)
                    .setParameter("pwd", password)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
    public Customer findById(int customerId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Customer.class, customerId);
           
        } finally {
            em.close();
        }
    }

   


    
   
}
