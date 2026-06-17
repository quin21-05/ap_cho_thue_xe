package com.example.uddd_oto.models;

import java.util.ArrayList;
import java.util.List;

public class SampleData {
    private static List<User> userList = null;
    private static List<Car> carList = null;
    private static List<Booking> bookingList = null;
    private static List<Payment> paymentList = null;

    public static List<User> getUsers() {
        if (userList == null) {
            userList = new ArrayList<>();
            userList.add(new User("admin001", "Administrator", "admin@gmail.com", "admin123", "0900000000", "0123456789", "B1-99999", "admin", "Hoạt động", "https://img.icons8.com/color/144/user-male-circle--v1.png", "2026-06-17", true));
            userList.add(new User("user001", "Nguyễn Văn Toàn", "toan@gmail.com", "123456", "0912345678", "0345678901", "B2-88888", "user", "Hoạt động", "https://img.icons8.com/color/144/user-male-circle--v1.png", "2026-06-17", true));
            userList.add(new User("user002", "Trần Thị Bình", "user2@gmail.com", "user123", "0987654321", "0567890123", "B2-77777", "user", "Hoạt động", "https://img.icons8.com/color/144/female-user.png", "2026-06-17", false));
            userList.add(new User("user003", "Lê Văn Sáu", "user3@gmail.com", "user123", "0933333333", "0789012345", "B2-66666", "user", "Hoạt động", "https://i.pravatar.cc/150?u=user3", "2026-06-18", true));
            userList.add(new User("user004", "Phạm Thị Định", "user4@gmail.com", "user123", "0944444444", "0901234567", "B2-55555", "user", "Khóa", "https://i.pravatar.cc/150?u=user4", "2026-06-19", false));
        }
        return userList;
    }

    public static List<Car> getCars() {
        if (carList == null) {
            carList = new ArrayList<>();
            carList.add(new Car("car001", "Toyota", "Vios", 2024, 5, 700000, "Sẵn sàng", CarImages.TOYOTA_VIOS, "Bến Tre"));
            carList.add(new Car("car002", "Hyundai", "Accent", 2023, 5, 650000, "Sẵn sàng", CarImages.HYUNDAI_ACCENT, "Bình Định"));
            carList.add(new Car("car003", "Kia", "Seltos", 2024, 5, 950000, "Sẵn sàng", CarImages.KIA_SELTOS, "Bình Dương"));
            carList.add(new Car("car004", "Mazda", "CX-5", 2024, 5, 1200000, "Sẵn sàng", CarImages.MAZDA_CX5, "Bình Phước"));
            carList.add(new Car("car005", "Ford", "Ranger", 2023, 5, 1100000, "Sẵn sàng", CarImages.FORD_RANGER, "Bình Thuận"));
            carList.add(new Car("car006", "Honda", "City", 2023, 5, 750000, "Sẵn sàng", CarImages.HONDA_CITY, "Bắc Ninh"));
            carList.add(new Car("car007", "Toyota", "Fortuner", 2024, 7, 1300000, "Sẵn sàng", CarImages.TOYOTA_FORTUNER, "An Giang"));
            carList.add(new Car("car008", "Mercedes-Benz", "AMG GT", 2023, 2, 8500000, "Sẵn sàng", CarImages.MERCEDES_AMG_GT, "Bà Rịa - Vũng Tàu"));
            carList.add(new Car("car009", "VinFast", "Lux A", 2024, 5, 1200000, "Sẵn sàng", CarImages.VINFAST_LUX_A, "Bắc Giang"));
            carList.add(new Car("car010", "VinFast", "VF7", 2023, 5, 1500000, "Đã thuê", CarImages.VINFAST_VF7, "Bắc Kạn"));
            carList.add(new Car("car011", "Lexus", "LS 500", 2024, 5, 7500000, "Sẵn sàng", CarImages.LEXUS_LS, "Bạc Liêu"));
            carList.add(new Car("car012", "Mitsubishi", "Xpander", 2024, 7, 850000, "Sẵn sàng", CarImages.FORD, "Cà Mau"));
            carList.add(new Car("car013", "BMW", "320i", 2023, 5, 2600000, "Sẵn sàng", CarImages.BMW_320I, "Cần Thơ"));
            carList.add(new Car("car014", "Mercedes-Benz", "C200", 2024, 5, 2500000, "Sẵn sàng", CarImages.MERCEDES_C200, "Cao Bằng"));
            carList.add(new Car("car015", "Audi", "A4", 2023, 5, 2400000, "Sẵn sàng", CarImages.AUDI_A4, "Đà Nẵng"));
            carList.add(new Car("car016", "Lexus", "ES250", 2024, 5, 3500000, "Đã thuê", CarImages.LEXUS_ES250, "Đắk Lắk"));
            carList.add(new Car("car017", "Volvo", "XC60", 2024, 5, 2800000, "Sẵn sàng", CarImages.VOLVO_XC60, "Đắk Nông"));
            carList.add(new Car("car018", "Porsche", "911", 2024, 2, 8000000, "Sẵn sàng", CarImages.PORSCHE_911, "Điện Biên"));
            carList.add(new Car("car019", "Suzuki", "XL7", 2024, 7, 800000, "Sẵn sàng", CarImages.SUZUKI_XL7, "Đồng Nai"));
            carList.add(new Car("car020", "Subaru", "Forester", 2023, 5, 1300000, "Sẵn sàng", CarImages.SUBARU_FORESTER, "Đồng Tháp"));
            carList.add(new Car("car021", "Nissan", "Navara", 2024, 5, 900000, "Sẵn sàng", CarImages.NISSAN_NAVARA, "Gia Lai"));
            carList.add(new Car("car022", "Peugeot", "2008", 2023, 5, 1000000, "Sẵn sàng", CarImages.PEUGEOT_2008, "Hà Giang"));
            carList.add(new Car("car023", "Toyota", "Camry", 2024, 5, 1800000, "Đã thuê", CarImages.TOYOTA_CAMRY, "Hà Nam"));
            carList.add(new Car("car024", "Hyundai", "SantaFe", 2024, 7, 1500000, "Sẵn sàng", CarImages.HYUNDAI_SANTAFE, "Hà Nội"));
            carList.add(new Car("car025", "Kia", "Carnival", 2024, 7, 2500000, "Sẵn sàng", CarImages.KIA_CARNIVAL, "Hà Tĩnh"));
            carList.add(new Car("car026", "Honda", "CR-V", 2024, 5, 1200000, "Sẵn sàng", CarImages.HONDA_CRV, "Hải Dương"));
            carList.add(new Car("car027", "Mazda", "3", 2023, 5, 850000, "Sẵn sàng", CarImages.MAZDA_3, "Hải Phòng"));
            carList.add(new Car("car028", "Ford", "Everest", 2024, 7, 1700000, "Sẵn sàng", CarImages.FORD_EVEREST, "Hậu Giang"));
            carList.add(new Car("car029", "Mitsubishi", "Outlander", 2023, 7, 1050000, "Đã thuê", CarImages.VOLVO_XC90, "Hòa Bình"));
            carList.add(new Car("car030", "VinFast", "VF9", 2024, 7, 2200000, "Sẵn sàng", CarImages.VINFAST_VF9, "Hưng Yên"));
            carList.add(new Car("car031", "BMW", "520i", 2023, 5, 3200000, "Sẵn sàng", CarImages.BMW_520I, "Khánh Hòa"));
            carList.add(new Car("car032", "Mercedes-Benz", "E300", 2024, 5, 3500000, "Sẵn sàng", CarImages.MERCEDES_E300, "Kiên Giang"));
            carList.add(new Car("car033", "Audi", "Q5", 2024, 5, 3000000, "Sẵn sàng", CarImages.AUDI_Q5, "Kon Tum"));
            carList.add(new Car("car034", "Lexus", "RX350", 2024, 5, 4500000, "Đã thuê", CarImages.LEXUS_RX350, "Lai Châu"));
            carList.add(new Car("car035", "Volvo", "XC90", 2024, 7, 4000000, "Sẵn sàng", CarImages.VOLVO_XC90, "Lâm Đồng"));
            carList.add(new Car("car036", "Porsche", "Cayenne", 2024, 5, 7500000, "Sẵn sàng", CarImages.PORSCHE_CAYENNE, "Lạng Sơn"));
        }
        return carList;
    }

    public static List<Payment> getPayments() {
        if (paymentList == null) {
            paymentList = new ArrayList<>();
            paymentList.add(new Payment("payment001", "booking001", 500000, "Momo", "2026-06-18", "Thành công"));
            paymentList.add(new Payment("payment002", "booking003", 2000000, "Ngân hàng", "2026-06-20", "Thành công"));
        }
        return paymentList;
    }

    public static List<Booking> getBookings() {
        if (bookingList == null) {
            bookingList = new ArrayList<>();
            bookingList.add(new Booking("booking001", "user001", "car001", "2026-06-20", "2026-06-22", 1400000, "Đã xác nhận"));
            bookingList.add(new Booking("booking002", "user002", "car002", "2026-06-25", "2026-06-27", 1300000, "Chờ xử lý"));
            bookingList.add(new Booking("booking003", "user003", "car011", "2026-06-21", "2026-06-23", 4800000, "Đã xác nhận"));
        }
        return bookingList;
    }

    public static Statistics getStatistics() {
        List<User> users = getUsers();
        List<Car> cars = getCars();
        List<Booking> bookings = getBookings();
        long totalRevenue = 0;
        for (Booking b : bookings) {
            if (b.getStatus().equals("Đã xác nhận")) {
                totalRevenue += b.getTotalPrice();
            }
        }
        return new Statistics(users.size(), cars.size(), bookings.size(), totalRevenue);
    }
}
