package com.example.uddd_oto.models;

public class User {
    private String userId;
    private String fullName;
    private String email;
    private String password;
    private String phone;
    private String idCard; // Căn cước công dân
    private String driverLicense; // Bằng lái xe
    private String role; // "admin" or "user"
    private String status; // "active" or "inactive"
    private String profileImage;
    private String createdAt;
    private boolean isLegalVerified; // Trạng thái xác thực pháp lý

    public User() {
    }

    public User(String userId, String fullName, String email, String password, String phone, String idCard, String driverLicense, String role, String status, String profileImage, String createdAt, boolean isLegalVerified) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.idCard = idCard;
        this.driverLicense = driverLicense;
        this.role = role;
        this.status = status;
        this.profileImage = profileImage;
        this.createdAt = createdAt;
        this.isLegalVerified = isLegalVerified;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getDriverLicense() {
        return driverLicense;
    }

    public void setDriverLicense(String driverLicense) {
        this.driverLicense = driverLicense;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isLegalVerified() {
        return isLegalVerified;
    }

    public void setLegalVerified(boolean legalVerified) {
        isLegalVerified = legalVerified;
    }
}
