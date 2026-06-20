package com.CarRent;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/seeAllBooking")
public class SeeAllBookings extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
        EntityManager em = emf.createEntityManager();

        try {
            List<Booking> bookings =
                    em.createQuery("SELECT b FROM Booking b", Booking.class)
                      .getResultList();

            req.setAttribute("Booked", bookings);

            req.getRequestDispatcher("showallbooking.jsp")
               .forward(req, resp);

        } finally {
            em.close();
            emf.close();
        }
    }
}