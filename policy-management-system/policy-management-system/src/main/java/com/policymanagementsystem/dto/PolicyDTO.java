package com.policymanagementsystem.dto;

import lombok.Data;

@Data
public class PolicyDTO {
	
	 private String policyName;
	    private double premiumAmount;
	    private int durationMonths;
	    private double coverageAmount;
	    private String policyType;
	    private boolean isActive;
	    private int policyId;

}
