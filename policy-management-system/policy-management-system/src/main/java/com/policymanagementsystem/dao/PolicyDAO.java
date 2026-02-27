package com.policymanagementsystem.dao;

import java.util.List;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import com.policymanagementsystem.entity.Policy;
import com.policymanagementsystem.util.JPAUtil;

@Repository
public class PolicyDAO {

	
    public List<Policy> findActivePolicies() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Policy p WHERE p.isActive = true",
                    Policy.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
    
    public void savePolicy(Policy policy) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(policy);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    public Policy findById(int policyId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Policy.class, policyId);
        } finally {
            em.close();
        }
    }

   
    public List<Policy> findByPolicyType(String policyType) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Policy p WHERE p.policyType = :type AND p.isActive = true",
                    Policy.class)
                    .setParameter("type", policyType)
                    .getResultList();
        } finally {
            em.close();
        }
    }

   
    public void updatePolicy(Policy policy) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(policy);
          
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    public List<Policy> findAllPolicies() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "FROM Policy",
                    Policy.class)
                    .getResultList();
            
        } finally {
            em.close();
        }
    }
}
