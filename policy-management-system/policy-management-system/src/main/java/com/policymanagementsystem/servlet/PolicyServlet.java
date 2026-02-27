package com.policymanagementsystem.servlet;

import com.policymanagementsystem.config.SpringConfig;
import com.policymanagementsystem.dto.PolicyDTO;
import com.policymanagementsystem.service.PolicyService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class PolicyServlet extends HttpServlet {

    private PolicyService policyService;

    @Override
    public void init() throws ServletException {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        policyService = context.getBean(PolicyService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "";

        switch (action) {

            case "adminDashboard":
                request.getRequestDispatcher("adminView.jsp").forward(request, response);
                break;

            case "add":
                request.getRequestDispatcher("Addpolicy.jsp").forward(request, response);
                break;

            case "viewAll":
                showViewAllPolicies(request, response);
                break;

            case "customerDashboard":
                request.getRequestDispatcher("Customerview.jsp").forward(request, response);
                break;

            case "viewActive":
                showActivePolicies(request, response);
                break;

            case "toggle":
                togglePolicy(request, response);
                break;

            default:
                response.sendRedirect("login");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "";

        switch (action) {
            case "save":
                savePolicy(request, response);
                break;
            default:
                doGet(request, response);
                break;
        }
    }

    private void showViewAllPolicies(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<PolicyDTO> policies = policyService.getAllPolicies();
        request.setAttribute("policies", policies);
        request.getRequestDispatcher("ViewAllPolicies.jsp").forward(request, response);
    }

    private void savePolicy(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PolicyDTO dto = new PolicyDTO();
        dto.setPolicyName(request.getParameter("policyName").trim());
        dto.setPremiumAmount(Double.parseDouble(request.getParameter("premiumAmount").trim()));
        dto.setDurationMonths(Integer.parseInt(request.getParameter("durationMonths").trim()));
        dto.setCoverageAmount(Double.parseDouble(request.getParameter("coverageAmount").trim()));
        dto.setPolicyType(request.getParameter("policyType").trim());

        policyService.addPolicy(dto);

        response.sendRedirect("policy?action=adminDashboard");
    }

    private void togglePolicy(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int policyId = Integer.parseInt(request.getParameter("policyId"));
        policyService.togglePolicyStatus(policyId);
        response.sendRedirect("policy?action=viewAll");
    }

    private void showActivePolicies(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<PolicyDTO> policies = policyService.getActivePolicies();
        request.setAttribute("policies", policies);
        request.getRequestDispatcher("ViewAllPolicies.jsp").forward(request, response);
    }
}