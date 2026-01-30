package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tap.daoImplimantion.RestaurantDaoImp;
import com.tap.model.Restaurant;



@WebServlet("/home")
public class HomeServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	System.out.println("Home servlet call");
	
	   RestaurantDaoImp restaurantDao=new RestaurantDaoImp();
	   
	   List<Restaurant> allrestaurants=restaurantDao.getAllRestaurants();
	 
	   req.setAttribute("restaurants", allrestaurants);
	   
	   
	     RequestDispatcher rd=req.getRequestDispatcher("home.jsp");
	     rd.forward(req, resp);
	   
	
	}
}
