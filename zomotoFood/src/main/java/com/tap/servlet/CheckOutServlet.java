package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.tap.daoImplimantion.OrderDAOImp;
import com.tap.daoImplimantion.OrderItemDAOImp;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;


@WebServlet("/checkout")
public class CheckOutServlet extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    resp.sendRedirect(req.getContextPath() + "/cart.jsp");
	}

	
	    @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        HttpSession session = req.getSession(false);

	        Cart cart = (Cart) session.getAttribute("cart");
	        User user = (User) session.getAttribute("user");
	        Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");

	        String address = req.getParameter("address");
	        String paymentMethod = req.getParameter("paymentMethod");

	     
	        if (user == null) {
	            resp.sendRedirect("login.jsp");
	            return;
	        }

	        
	        if (cart == null || cart.getItems().isEmpty()) {
	            resp.sendRedirect("cart.jsp");
	            return;
	        }

	       
	        Order order = new Order();
	        order.setUserId(user.getUserId());
	        order.setRestaurantId(restaurantId);
	        order.setAddress(address);
	        order.setPaymentMethod(paymentMethod);
	        order.setStatus("PENDING");
	        order.setOrderDate(new Timestamp(System.currentTimeMillis()));

	        double total = 0;
	        for (CartItem item : cart.getItems().values()) {
	            total += item.getPrice() * item.getQuantity();
	        }
	        order.setTotalAmount(total);

	        
	        OrderDAOImp orderDAO = new OrderDAOImp();
	        int orderId = orderDAO.addOrder(order);

	        if (orderId <= 0) {
	            throw new ServletException("Order not inserted");
	        }

	     
	        OrderItemDAOImp itemDAO = new OrderItemDAOImp();

	        for (CartItem item : cart.getItems().values()) {
	            OrderItem oi = new OrderItem();
	            oi.setOrderId(orderId);
	            oi.setMenuId(item.getItemId());
	            oi.setQuantity(item.getQuantity());
	            oi.setItemTotal(item.getPrice() * item.getQuantity());

	            boolean inserted = itemDAO.addOrderItem(oi);
	            if (!inserted) {
	                throw new ServletException("Order item insert failed");
	            }
	        }

	       
	        session.removeAttribute("cart");
	        session.removeAttribute("oldRestaurantId");

	        resp.sendRedirect("orderConfirmation.jsp");
	    }
	}

	

