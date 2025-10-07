package baitap03.entity;

import java.util.Scanner;

public class Order {
    // Fields
    private static int autoIncrementId = 0;
    private int orderId;
    private String customerName;
    private String phoneNumber;
    private String address;
    private float orderAmount;
    private String status;

    // Constructors
    // Default constructor
    public Order() {
        this.orderId = autoIncrementId++;
        this.status = "Pending";
    }

    // Parameter constructor
    public Order(int orderId, String customerName, String phoneNumber, String address, float orderAmount, String status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.orderAmount = orderAmount;
        this.status = status;
    }

    // Method
    // Getter/setter method
    public static int getAutoIncrementId() {
        return autoIncrementId;
    }

    public static void setAutoIncrementId(int autoIncrementId) {
        Order.autoIncrementId = autoIncrementId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public float getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(float orderAmount) {
        this.orderAmount = orderAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Behavior method
    public void inputData(Scanner scanner) {
        System.out.println("Nhập mã đơn hàng : ");
        this.orderId = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập tên khách hàng: ");
        this.customerName = scanner.nextLine();
        System.out.println("Nhập số điện thoại : ");
        this.phoneNumber = scanner.nextLine();
        System.out.println("Nhập địa chỉ: ");
        this.address = scanner.nextLine();
        System.out.println("Nhập giá trị đơn hàng: ");
        this.orderAmount = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập trạng thái đơn hàng: ");
        this.status = scanner.nextLine();
    }

    @Override
    public String toString() {
        return String.format("Mã đơn hàng: %d| Tên khách hàng: %s| Số điện thoại: %s| Địa chỉ: %s| Giá trị đơn hàng: %.1f| Trạng thái đơn hàng :%s", orderId, customerName, phoneNumber, address, orderAmount, status);
    }


}
