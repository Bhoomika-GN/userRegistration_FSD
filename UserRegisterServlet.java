package com.tap.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;

import com.tap.dao.UserRegisterDAO;
import com.tap.daoImpl.UserRegisterDAOImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UserRegisterServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String firstname = req.getParameter("firstname");
		String lastname = req.getParameter("lastname");
		String email = req.getParameter("email");
		String phonenumber = req.getParameter("phonenumber");
		String address = req.getParameter("address");
		String password = req.getParameter("password");
		
		String createdDateStr = req.getParameter("createdDate");  // "2026-02-17 12:41:00"
		Timestamp createdDate = null;
		try {
		    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		    createdDate = new Timestamp(sdf.parse(createdDateStr).getTime());
		} catch (Exception e) {
		    createdDate = new Timestamp(System.currentTimeMillis());  // Fallback
		}
		
		
		User user = new User(firstname, lastname, email, phonenumber, address, password, createdDate);
		UserRegisterDAO daoImpl = new UserRegisterDAOImpl();
		int res = daoImpl.addUser(user);
		
		PrintWriter out = resp.getWriter();
		
		if(res == 1)
		{
			out.println("Hi " + firstname + " " + lastname + ", Your Registration is Successful.");
		}
		else {
			out.println("Hi " + firstname + " " + lastname + ", Sorry..... Your Registration was UnSuccessful.");
		}

	}

}
