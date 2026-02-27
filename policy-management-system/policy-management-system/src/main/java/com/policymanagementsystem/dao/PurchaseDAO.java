package com.policymanagementsystem.dao;

import java.util.List;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import com.policymanagementsystem.entity.Purchase;
import com.policymanagementsystem.util.JPAUtil;

@Repository
public class PurchaseDAO {

   
    public void savePurchase(Purchase purchase) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(purchase);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    public List<Purchase> findPurchasesByCustomer(int customerId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Purchase p WHERE p.customer.customerId = :customerId",
                    Purchase.class)
                    .setParameter("customerId", customerId)
                    .getResultList();
            
        } finally {
            em.close();
        }
    }


    public List<Purchase> findAllPurchases() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Purchase",
                    Purchase.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
    public Purchase findById(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Purchase.class, id);
        } finally {
            em.close();
        }
    }


    public List<Purchase> findActivePurchasesByCustomer(int customerId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Purchase p WHERE p.customer.customerId = :customerId " +
                    "AND p.status = :status",
                    Purchase.class)
                    .setParameter("customerId", customerId)
                    .setParameter("status", "ACTIVE")
                    .getResultList();
        } finally {
            em.close();
        }
    }

   
   
}
