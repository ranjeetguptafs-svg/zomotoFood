package com.tap.servlet;

import com.tap.model.Menu;   
import java.io.IOException;

import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tap.daoImplimantion.MenuDaoImp;


@WebServlet("/menu")
public class MenuServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		 System.out.println("MenuServlet called");
		 
		 int rid=Integer.parseInt(req.getParameter("restaurantId"));
		 
		 MenuDaoImp menuImp=new MenuDaoImp();
		 List<Menu> menuList=menuImp.getMenuByRestaurantId(rid);
		 
		req.setAttribute("menus", menuList); 
		 
		RequestDispatcher rd=req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
		
	}
}
