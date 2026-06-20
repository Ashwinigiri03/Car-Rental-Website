package com.CarRent;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/deleteBooking")
public class DeleteBooking extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        // 1. Find booking
        Booking b = em.find(Booking.class, id);

        if (b != null) {

            // 2. Get car from booking
            Car car = b.getC();

            // 3. Make car AVAILABLE again
            car.setStatus("available");

            // 4. Delete booking
            em.remove(b);
        }

        em.getTransaction().commit();

        em.close();
        emf.close();

        // back to booking page
        resp.sendRedirect("seeAllBooking");
    }
}