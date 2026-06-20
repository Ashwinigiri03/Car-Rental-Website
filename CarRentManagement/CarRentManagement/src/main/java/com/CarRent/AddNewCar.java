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

@WebServlet("/addNewCar")
public class AddNewCar extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {

            String brand = req.getParameter("brand");
            String carNo = req.getParameter("carno");
            String ownerName = req.getParameter("ownername");
            long ownerNo = Long.parseLong(req.getParameter("ownerno"));
            int price = Integer.parseInt(req.getParameter("price"));
            int seats = Integer.parseInt(req.getParameter("seats"));
            String fuel = req.getParameter("fuel");

            Car c = new Car(brand, carNo, ownerName, ownerNo, price, seats, fuel);

            EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
            EntityManager em = emf.createEntityManager();
            EntityTransaction et = em.getTransaction();

            et.begin();
            em.persist(c);
            et.commit();

            em.close();
            emf.close();

            req.getRequestDispatcher("admin.html").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Error while adding car.");
        }
    }
}