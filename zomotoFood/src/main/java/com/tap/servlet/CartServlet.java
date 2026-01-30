package com.tap.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.tap.dao.MenuDAO;
import com.tap.daoImplimantion.MenuDaoImp;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
	
	  @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		  
		  
		  HttpSession session=req.getSession();
		     Cart cart=(Cart) session.getAttribute("cart");
	  
		   Integer oldRestaurantId=(Integer) session.getAttribute("oldRestaurantId");   // this coming from session
		   
		  int restaurantId=Integer.parseInt(req.getParameter("restaurantId"));   // this coming from menu.jsp
		  
		  
		  
		  if(cart==null || oldRestaurantId!=restaurantId) {
			     cart=new Cart(); 
			     session.setAttribute("cart", cart);
		    	 session.setAttribute("oldRestaurantId", restaurantId);
			     
		  }
		  
		  
		  String action=req.getParameter("action");
		  
		  if(action.equals("add")) {
			  addItemToCart(req,cart);
		  }else if(action.equals("update")) {
			   updateCartItem(req,cart);
		  }else if(action.equals("remove")) {
			   removeItemFromCart(req,cart);
		  }

		  
		  
		  resp.sendRedirect("cart.jsp");
	
		  }
	 
	  
	  
	


	  private void addItemToCart(HttpServletRequest req, Cart cart){

		    int itemId = Integer.parseInt(req.getParameter("itemId"));
		    int quantity = Integer.parseInt(req.getParameter("quantity"));

		    MenuDaoImp menuDAO = new MenuDaoImp();
			Menu menuItem = menuDAO.getMenuById(itemId);

			if (menuItem != null) {   // ✅ IMPORTANT CHECK
			    String itemName = menuItem.getItemName();
			    double itemPrice = menuItem.getPrice();

			    CartItem cartItem =
			        new CartItem(itemId, itemName, quantity, itemPrice);

			    cart.addItem(cartItem);
			}
		}
		
		 
		 	  
		
		


		private void updateCartItem(HttpServletRequest req, Cart cart) {
		
			int itemId=Integer.parseInt(req.getParameter("itemId"));
			int quantity=Integer.parseInt(req.getParameter("quantity"));
			cart.updateItem(itemId, quantity);
	}

		
		
		private void removeItemFromCart(HttpServletRequest req, Cart cart) {
			
			int	itemId=Integer.parseInt(req.getParameter("itemId"));
			cart.removeItem(itemId);
		}


	
 
    
}
