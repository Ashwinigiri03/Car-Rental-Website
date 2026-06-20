package com.CarRent;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.JoinColumn;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @ManyToOne
    @JoinColumn(name = "car_id", referencedColumnName = "id") 
    Car c;

    private String fromDate;
    private String toDate;
    private String customerName;
    private String customerNumber;
    private int fare;

    public Booking() {}

    public Booking(Car c, String fromDate, String toDate,
                   String customerName, String customerNumber, int fare) {
        this.c = c;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.customerName = customerName;
        this.customerNumber = customerNumber;
        this.fare = fare;
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Car getC() { return c; }
    public void setC(Car c) { this.c = c; }

    public String getFromDate() { return fromDate; }
    public void setFromDate(String fromDate) { this.fromDate = fromDate; }

    public String getToDate() { return toDate; }
    public void setToDate(String toDate) { this.toDate = toDate; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerNumber() { return customerNumber; }
    public void setCustomerNumber(String customerNumber) { this.customerNumber = customerNumber; }

    public int getFare() { return fare; }
    public void setFare(int fare) { this.fare = fare; }
}

