package com.policymanagementsystem.servlet;

import com.policymanagementsystem.config.SpringConfig;
import com.policymanagementsystem.dto.PurchaseDTO;
import com.policymanagementsystem.service.PurchaseService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class PurchaseServlet extends HttpServlet {

    private PurchaseService purchaseService;

    @Override
    public void init() throws ServletException {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        purchaseService = context.getBean(PurchaseService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "";

        switch (action) {

            case "buy":
                request.getRequestDispatcher("Buypolicy.jsp").forward(request, response);
                break;

            case "history":
                showPurchaseHistory(request, response);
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
                buyPolicy(request, response);
                break;
            default:
                doGet(request, response);
                break;
        }
    }

    private void buyPolicy(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        int customerId = (int) session.getAttribute("customerId");

        PurchaseDTO dto = new PurchaseDTO();
        dto.setCustomerId(customerId);
        dto.setPolicyId(Integer.parseInt(request.getParameter("policyId").trim()));

        boolean success = purchaseService.purchasePolicy(dto);

        if (success) {
            response.sendRedirect("purchase?action=history");
        } else {
            request.setAttribute("errorMessage", "Purchase failed. Policy may be inactive.");
            showPurchaseHistory(request, response);
        }
    }

    private void showPurchaseHistory(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        int customerId = (int) session.getAttribute("customerId");

        List<PurchaseDTO> purchases = purchaseService.getPurchaseHistory(customerId);

        request.setAttribute("purchases", purchases);
        request.getRequestDispatcher("Purchasehistory.jsp").forward(request, response);
    }
}