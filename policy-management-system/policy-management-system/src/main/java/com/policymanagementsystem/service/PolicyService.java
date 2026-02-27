package com.policymanagementsystem.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.policymanagementsystem.dao.PolicyDAO;
import com.policymanagementsystem.dto.PolicyDTO;
import com.policymanagementsystem.entity.Policy;

@Service
public class PolicyService {

    @Autowired
    private PolicyDAO policyDAO;

    public void addPolicy(PolicyDTO dto) {

        Policy policy = new Policy();
        policy.setPolicyName(dto.getPolicyName());
        policy.setPremiumAmount(dto.getPremiumAmount());
        policy.setDurationMonths(dto.getDurationMonths());
        policy.setCoverageAmount(dto.getCoverageAmount());
        policy.setPolicyType(dto.getPolicyType());
        policy.setActive(true);
        policy.setCreatedDate(LocalDateTime.now());

        policyDAO.savePolicy(policy);
    }

    public List<PolicyDTO> getAllPolicies() {

        List<Policy> policies = policyDAO.findAllPolicies();
        List<PolicyDTO> dtoList = new ArrayList<>();

        for (Policy policy : policies) {
            PolicyDTO dto = new PolicyDTO();
            dto.setPolicyId(policy.getPolicyId());
            dto.setPolicyName(policy.getPolicyName());
            dto.setPremiumAmount(policy.getPremiumAmount());
            dto.setDurationMonths(policy.getDurationMonths());
            dto.setCoverageAmount(policy.getCoverageAmount());
            dto.setPolicyType(policy.getPolicyType());
            dto.setActive(policy.isActive());
            dtoList.add(dto);
        }

        return dtoList;
    }

    public List<PolicyDTO> getActivePolicies() {

        List<Policy> policies = policyDAO.findActivePolicies();
        List<PolicyDTO> dtoList = new ArrayList<>();

        for (Policy policy : policies) {
            PolicyDTO dto = new PolicyDTO();
            dto.setPolicyId(policy.getPolicyId());
            dto.setPolicyName(policy.getPolicyName());
            dto.setPremiumAmount(policy.getPremiumAmount());
            dto.setDurationMonths(policy.getDurationMonths());
            dto.setCoverageAmount(policy.getCoverageAmount());
            dto.setPolicyType(policy.getPolicyType());
            dto.setActive(policy.isActive());
            dtoList.add(dto);
        }

        return dtoList;
    }

    public List<PolicyDTO> getPoliciesByType(String policyType) {

        List<Policy> policies = policyDAO.findByPolicyType(policyType);
        List<PolicyDTO> dtoList = new ArrayList<>();

        for (Policy policy : policies) {
            PolicyDTO dto = new PolicyDTO();
            dto.setPolicyId(policy.getPolicyId());
            dto.setPolicyName(policy.getPolicyName());
            dto.setPremiumAmount(policy.getPremiumAmount());
            dto.setDurationMonths(policy.getDurationMonths());
            dto.setCoverageAmount(policy.getCoverageAmount());
            dto.setPolicyType(policy.getPolicyType());
            dto.setActive(policy.isActive());
            dtoList.add(dto);
        }

        return dtoList;
    }

    public void togglePolicyStatus(int policyId) {

        Policy policy = policyDAO.findById(policyId);

        if (policy != null) {
            policy.setActive(!policy.isActive());
            policyDAO.updatePolicy(policy);
        }
    }

    public Policy getPolicyById(int policyId) {
        return policyDAO.findById(policyId);
    }
}