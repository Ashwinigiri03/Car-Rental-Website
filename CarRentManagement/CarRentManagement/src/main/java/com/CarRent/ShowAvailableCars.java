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

@WebServlet("/showAvailableCars")
public class ShowAvailableCars extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
        EntityManager em = emf.createEntityManager();

        List<Car> cars = em.createQuery(
                "SELECT c FROM Car c WHERE c.status = 'available'",
                Car.class
        ).getResultList();

        req.setAttribute("availablecars", cars);

        req.getRequestDispatcher("ShowAvailableCars.jsp")
           .forward(req, resp);

        em.close();
        emf.close();
    }
}