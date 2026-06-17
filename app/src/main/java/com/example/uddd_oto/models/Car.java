package com.example.uddd_oto.models;

public class Car {
    private String carId;
    private String brand;
    private String model;
    private int year;
    private int seats;
    private long pricePerDay;
    private String status; // "available", "maintenance"
    private String carImage;
    private String location;

    public Car() {
    }

    public Car(String carId, String brand, String model, int year, int seats, long pricePerDay, String status, String carImage, String location) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.seats = seats;
        this.pricePerDay = pricePerDay;
        this.status = status;
        this.carImage = carImage;
        this.location = location;
    }

    public String getCarId() {
        return carId;
    }

    public void setCarId(String carId) {
        this.carId = carId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public long getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(long pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCarImage() {
        return carImage;
    }

    public void setCarImage(String carImage) {
        this.carImage = carImage;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
