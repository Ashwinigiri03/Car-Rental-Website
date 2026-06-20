package com.CarRent;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String brand;
    private String carno;
    private String ownername;
    private long ownerno;
    private int price;
    private int seats;
    private String fuel;

    // default status
    private String status = "available";

    // getters & setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCarno() {
        return carno;
    }

    public void setCarno(String carno) {
        this.carno = carno;
    }

    public String getOwnername() {
        return ownername;
    }

    public void setOwnername(String ownername) {
        this.ownername = ownername;
    }

    public long getOwnerno() {
        return ownerno;
    }

    public void setOwnerno(long ownerno) {
        this.ownerno = ownerno;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public String getFuel() {
        return fuel;
    }

    public void setFuel(String fuel) {
        this.fuel = fuel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // constructors

    public Car() {
    }

    public Car(String brand, String carno, String ownername,
               long ownerno, int price, int seats, String fuel) {

        this.brand = brand;
        this.carno = carno;
        this.ownername = ownername;
        this.ownerno = ownerno;
        this.price = price;
        this.seats = seats;
        this.fuel = fuel;
        this.status = "available";
    }

    @Override
    public String toString() {
        return "Car [id=" + id +
                ", brand=" + brand +
                ", carno=" + carno +
                ", ownername=" + ownername +
                ", ownerno=" + ownerno +
                ", price=" + price +
                ", seats=" + seats +
                ", fuel=" + fuel +
                ", status=" + status + "]";
    }
}