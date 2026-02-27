package com.policymanagementsystem.dto;

import java.time.LocalDateTime;

import lombok.Data;


@Data
public class PurchaseDTO {
	
	private int customerId;     
    private int policyId;     

    
    private int purchaseId;
    private String customerName;    
    private String policyName;      
    private String policyType;      
    private double premiumAmount;   
    private long durationMonths;     
    private LocalDateTime purchaseDate;
    private double totalPremiumPaid;
    private String status;

}
