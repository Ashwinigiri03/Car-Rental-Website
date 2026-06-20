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

@WebServlet("/bookCar")
public class BookCar extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int carId = Integer.parseInt(req.getParameter("carId"));

        String fromDate = req.getParameter("fromDate");
        String toDate = req.getParameter("toDate");
        String customerName = req.getParameter("customerName");
        String customerNumber = req.getParameter("customerNumber");
       

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();

   
        Car c = em.find(Car.class, carId);

        int price = c.getPrice();
        int fare=price*2;
        
        
        Booking b = new Booking(c, fromDate, toDate, customerName, customerNumber, fare);

        c.setStatus("Not Available");

        em.persist(b);

        et.commit();

  


        resp.getWriter().print("CAR BOOKED SUCCESSFULLY");
    }
}

