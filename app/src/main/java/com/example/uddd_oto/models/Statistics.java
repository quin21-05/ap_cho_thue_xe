package com.example.uddd_oto.models;

public class Statistics {
    private int totalUsers;
    private int totalCars;
    private int totalBookings;
    private long totalRevenue;

    public Statistics() {
    }

    public Statistics(int totalUsers, int totalCars, int totalBookings, long totalRevenue) {
        this.totalUsers = totalUsers;
        this.totalCars = totalCars;
        this.totalBookings = totalBookings;
        this.totalRevenue = totalRevenue;
    }

    public int getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(int totalUsers) {
        this.totalUsers = totalUsers;
    }

    public int getTotalCars() {
        return totalCars;
    }

    public void setTotalCars(int totalCars) {
        this.totalCars = totalCars;
    }

    public int getTotalBookings() {
        return totalBookings;
    }

    public void setTotalBookings(int totalBookings) {
        this.totalBookings = totalBookings;
    }

    public long getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(long totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}
