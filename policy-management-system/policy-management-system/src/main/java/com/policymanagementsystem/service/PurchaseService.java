package com.policymanagementsystem.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.policymanagementsystem.dao.CustomerDAO;
import com.policymanagementsystem.dao.PolicyDAO;
import com.policymanagementsystem.dao.PurchaseDAO;
import com.policymanagementsystem.dto.PurchaseDTO;
import com.policymanagementsystem.entity.Customer;
import com.policymanagementsystem.entity.Policy;
import com.policymanagementsystem.entity.Purchase;

@Service
	public class PurchaseService {

	    @Autowired
	    private PurchaseDAO purchaseDAO;

	    @Autowired
	    private CustomerDAO customerDAO;
	  

	    @Autowired
	    private PolicyDAO policyDAO;
	 

	   
	    public boolean purchasePolicy(PurchaseDTO dto) {

	        Customer customer = customerDAO.findById(dto.getCustomerId());
	        if (customer == null) {
	            return false;
	            
	        }

	       
	        Policy policy = policyDAO.findById(dto.getPolicyId());
	        if (policy == null || !policy.isActive()) {
	            return false;
	           
	        }

	       
	        Purchase purchase = new Purchase();
	        purchase.setCustomer(customer);
	    

	        purchase.setPolicy(policy);
	       

	        purchase.setPurchaseDate(LocalDateTime.now());


	        purchase.setTotalPremiumPaid(policy.getPremiumAmount());
	  

	        purchase.setStatus("ACTIVE");
	    

	        purchaseDAO.savePurchase(purchase);

	        return true;
	        
	    }

	 
	    public List<PurchaseDTO> getPurchaseHistory(int customerId) {

	       
	        List<Purchase> purchases = purchaseDAO.findPurchasesByCustomer(customerId);

	        List<PurchaseDTO> dtoList = new ArrayList<>();

	        for (Purchase purchase : purchases) {
	            PurchaseDTO dto = new PurchaseDTO();
	            dto.setPurchaseId(purchase.getId());

	            
	            dto.setCustomerName(purchase.getCustomer().getCustomerName());

	       
	            dto.setPolicyName(purchase.getPolicy().getPolicyName());
	            dto.setPolicyType(purchase.getPolicy().getPolicyType());
	            dto.setPremiumAmount(purchase.getPolicy().getPremiumAmount());
	            dto.setDurationMonths(purchase.getPolicy().getDurationMonths());

	            dto.setPurchaseDate(purchase.getPurchaseDate());
	            dto.setTotalPremiumPaid(purchase.getTotalPremiumPaid());
	            dto.setStatus(purchase.getStatus());

	            dtoList.add(dto);
	        }

	        return dtoList;
	  
	    }

	
	    public List<PurchaseDTO> getAllPurchases() {

	        List<Purchase> purchases = purchaseDAO.findAllPurchases();

	        List<PurchaseDTO> dtoList = new ArrayList<>();

	        for (Purchase purchase : purchases) {
	            PurchaseDTO dto = new PurchaseDTO();
	            dto.setPurchaseId(purchase.getId());
	            dto.setCustomerName(purchase.getCustomer().getCustomerName());
	            dto.setPolicyName(purchase.getPolicy().getPolicyName());
	            dto.setPolicyType(purchase.getPolicy().getPolicyType());
	            dto.setPremiumAmount(purchase.getPolicy().getPremiumAmount());
	            dto.setDurationMonths(purchase.getPolicy().getDurationMonths());
	            dto.setPurchaseDate(purchase.getPurchaseDate());
	            dto.setTotalPremiumPaid(purchase.getTotalPremiumPaid());
	            dto.setStatus(purchase.getStatus());
	            dtoList.add(dto);
	        }

	        return dtoList;
	    }

	    
	    public List<PurchaseDTO> getActivePurchases(int customerId) {

	        List<Purchase> purchases = purchaseDAO.findActivePurchasesByCustomer(customerId);

	        List<PurchaseDTO> dtoList = new ArrayList<>();

	        for (Purchase purchase : purchases) {
	            PurchaseDTO dto = new PurchaseDTO();
	            dto.setPurchaseId(purchase.getId());
	            dto.setPolicyName(purchase.getPolicy().getPolicyName());
	            dto.setPolicyType(purchase.getPolicy().getPolicyType());
	            dto.setPremiumAmount(purchase.getPolicy().getPremiumAmount());
	            dto.setDurationMonths(purchase.getPolicy().getDurationMonths());
	            dto.setPurchaseDate(purchase.getPurchaseDate());
	            dto.setTotalPremiumPaid(purchase.getTotalPremiumPaid());
	            dto.setStatus(purchase.getStatus());
	            dtoList.add(dto);
	        }

	        return dtoList;
	    }
	}

