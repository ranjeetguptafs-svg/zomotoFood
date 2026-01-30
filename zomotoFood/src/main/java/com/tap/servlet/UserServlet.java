package com.tap.servlet;

import java.io.IOException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tap.daoImplimantion.UserDaoImp;
import com.tap.model.User;

@WebServlet("/user")
public class UserServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Show user registration page
        req.getRequestDispatcher("register.jsp").forward(req, resp);
    }

	
	 @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	    String name = req.getParameter("name");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String address = req.getParameter("address");
        String role = req.getParameter("role");
        
        User user = new User(
                0,                  // userId (auto-generated)
                name,
                username,
                password,
                email,
                phone,
                address,
                role,
                new Date(),          // createdDate
                null                // loginIdDate
        );
        
        UserDaoImp userDao=new UserDaoImp();
        userDao.addUser(user);

        resp.sendRedirect("login.jsp");
      		
		 
	}
	
}
