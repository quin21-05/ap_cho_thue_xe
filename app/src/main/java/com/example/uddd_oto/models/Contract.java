package com.example.uddd_oto.models;

public class Contract {
    private String contractId;
    private String bookingId;
    private String contractDate;
    private long depositAmount;
    private String status; // "active", "completed"

    public Contract() {
    }

    public Contract(String contractId, String bookingId, String contractDate, long depositAmount, String status) {
        this.contractId = contractId;
        this.bookingId = bookingId;
        this.contractDate = contractDate;
        this.depositAmount = depositAmount;
        this.status = status;
    }

    public String getContractId() {
        return contractId;
    }

    public void setContractId(String contractId) {
        this.contractId = contractId;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getContractDate() {
        return contractDate;
    }

    public void setContractDate(String contractDate) {
        this.contractDate = contractDate;
    }

    public long getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(long depositAmount) {
        this.depositAmount = depositAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
