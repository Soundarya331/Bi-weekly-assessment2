package com.policymanagementsystem.servlet;

import com.policymanagementsystem.config.SpringConfig;
import com.policymanagementsystem.entity.Customer;
import com.policymanagementsystem.service.CustomerService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

	private CustomerService customerService;

	private static final String ADMIN_USERNAME = "admin";
	private static final String ADMIN_PASSWORD = "admin123";

	@Override
	public void init() throws ServletException {
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
		customerService = context.getBean(CustomerService.class);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("login.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String role = request.getParameter("role");
		String customerName = request.getParameter("customerName");
		String password = request.getParameter("password");

		if ("admin".equals(role)) {

			if (ADMIN_USERNAME.equals(customerName.trim()) && ADMIN_PASSWORD.equals(password.trim())) {

				HttpSession session = request.getSession();
				session.setAttribute("role", "admin");
				session.setAttribute("adminName", customerName.trim());

				response.sendRedirect("policy?action=adminDashboard");

			} else {
				request.setAttribute("errorMessage", "Invalid admin credentials");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}

		} else if ("customer".equals(role)) {

			Customer customer = customerService.loginCustomer(customerName.trim(), password.trim());

			if (customer != null) {

				HttpSession session = request.getSession();
				session.setAttribute("role", "customer");
				session.setAttribute("customerId", customer.getCustomerId());
				session.setAttribute("customerName", customer.getCustomerName());

				response.sendRedirect("policy?action=customerDashboard");

			} else {
				request.setAttribute("errorMessage", "Invalid username or password");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}

		} else {
			request.setAttribute("errorMessage", "Please select a role");
			request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}
}