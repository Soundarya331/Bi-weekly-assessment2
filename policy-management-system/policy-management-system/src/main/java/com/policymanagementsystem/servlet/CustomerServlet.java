package com.policymanagementsystem.servlet;

import com.policymanagementsystem.config.SpringConfig;
import com.policymanagementsystem.dto.CustomerDTO;
import com.policymanagementsystem.service.CustomerService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class CustomerServlet extends HttpServlet {

    private CustomerService customerService;

    @Override
    public void init() throws ServletException {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfig.class);
        customerService = context.getBean(CustomerService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "";

        switch (action) {
            case "register":
                // just show register form
                request.getRequestDispatcher("register.jsp")
                       .forward(request, response);
                break;
            default:
                request.getRequestDispatcher("register.jsp")
                       .forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "";

        switch (action) {
            case "save":
                registerCustomer(request, response);
                break;
            default:
                doGet(request, response);
                break;
        }
    }

    private void registerCustomer(HttpServletRequest request,
                                  HttpServletResponse response)
            throws ServletException, IOException {

        String customerName = request.getParameter("customerName");
        String password     = request.getParameter("password");
        String email        = request.getParameter("email");
        String phoneStr     = request.getParameter("phoneNumber");

        CustomerDTO dto = new CustomerDTO();
        dto.setCustomerName(customerName.trim());
        dto.setPassword(password.trim());
        dto.setEmail(email.trim());
        dto.setPhoneNumber(Long.parseLong(phoneStr.trim()));

        boolean success = customerService.registerCustomer(dto);

        if (success) {
            response.sendRedirect("login.jsp");
        } else {
            request.setAttribute("errorMessage",
                    "Email already registered");
            request.getRequestDispatcher("register.jsp")
                   .forward(request, response);
        }
    }
}