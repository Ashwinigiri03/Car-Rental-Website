package com.CarRent;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/completeBooking")
public class CompleteBooking extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 int Booking_Id = Integer.parseInt(req.getParameter("Booking_Id"));
		 EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
	        EntityManager em = emf.createEntityManager();
	        EntityTransaction et=em.getTransaction();
	        et.begin();
	         Booking b=em.find(Booking.class, Booking_Id);
	         b.c.setStatus("available");
	         em.remove(b);
	        et.commit();
	        resp.getWriter().print("BOOKING COMPLETED!!!");
	}

}
