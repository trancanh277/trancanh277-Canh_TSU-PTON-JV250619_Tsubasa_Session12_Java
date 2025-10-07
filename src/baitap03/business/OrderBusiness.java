package baitap03.business;

import baitap02.entity.Order;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class OrderBusiness {
    List<Order> orderList = new ArrayList<>();

    public Order createOder(Scanner scanner) {
        Order order = new Order();
        while (true) {
            System.out.println("Nhập tên khách hàng (6-100 ký tự):  ");
            String customerName = scanner.nextLine();
            if (customerName.matches("^[\\p{L}\\s]{6,100}$")) {
                order.setCustomerName(customerName);
                break;
            } else {
                System.err.println("Tên khách hàng phải từ 6-100 ký tự! Vui lòng nhập lại !");
            }
        }

        while (true) {
            System.out.println("Nhập số điện thoại khách hàng (số điện thoại di động Việt Nam)");
            String phoneNumber = scanner.nextLine();
            if (phoneNumber.matches("^(03|05|07|08|09)\\d{8}$")) {
                order.setPhoneNumber(phoneNumber);
                break;
            } else {
                System.err.println("Số điện thoại bạn nhập không hợp lệ ! Vui lòng nhập lại !");
            }
        }

        while (true) {
            System.out.println("Nhập địa chỉ giao hàng : ");
            String address = scanner.nextLine();
            if (address != null && !address.isEmpty()) {
                order.setAddress(address);
                break;
            } else {
                System.err.println("Địa chỉ không được để trống! Vui lòng nhập lại!");
            }
        }

        while (true) {
            System.out.println("Nhập giá trị đơn hàng : ");
            try {
                float orderAmount = Float.parseFloat(scanner.nextLine());
                if (orderAmount > 0) {
                    order.setOrderAmount(orderAmount);
                    break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Lỗi : Giá trị bạn nhập vào không phải là số !");
            } catch (Exception e) {
                System.err.println("Lỗi: " + e.getMessage());
            }
        }
        return order;
    }

    public void addOrder(Order order) {
        orderList.add(order);
    }

    public void displayOrders() {
        orderList.sort(Comparator.comparing(Order::getOrderAmount).reversed());
        for (Order order : orderList) {
            System.out.println(order);
        }
    }

    // In theo kiểu bảng
    /*
     *
     * */

    public Order findOrderById(int orderId) {
        return orderList.stream()
                .filter(order -> order.getOrderId() == orderId)
                .findFirst()
                .orElse(null);

    }

    public void updateStatus(Scanner scanner) {
        System.out.println("Nhập vào mã đơn hàng ");
        int id = Integer.parseInt(scanner.nextLine());
        Order order = findOrderById(id);
        String result = order.getStatus();
        while (true) {
            System.out.println("Trạng thái đơn hàng hiện tại :" + result);
            System.out.println("Nhập vào trạng thái đơn hàng bạn muốn cập nhật(Pending->Shipped->Delivered) :");
            String newStatus = scanner.nextLine();
            if (result.equals("Pending") && newStatus.equals("Shipped")) {
                order.setStatus(newStatus);
                System.out.println("Cập nhật đơn hàng thành công");
                break;
            } else if (result.equals("Shipped") && newStatus.equals("Delivered")) {
                order.setStatus(newStatus);
                System.out.println("Cập nhật đơn hàng thành công");
                break;
            } else {
                System.err.println("Trạng thái đơn hàng bạn cập nhật không hợp lệ ! Vui lòng nhập lại");
            }

        }
    }

    public void deleteOrderById(Scanner scanner) {

        while (true) {
            System.out.println("Nhập id đơn hàng bạn muốn xóa(chỉ được xóa khi trạng thái là pending) : ");
            try {
                int id = Integer.parseInt(scanner.nextLine());
                Order order = findOrderById(id);
                if (order != null && order.getStatus().equals("Pending")) {
                    orderList.remove(order);
                    System.out.println("Xóa thành công đơn hàng!");
                    break;
                } else if (order != null) {
                    System.err.println("Trạng thái đơn hàng hiện tại không phải là Pending ! Không thể xóa!");
                    break;
                } else {
                    System.err.println("Đơn hàng bạn nhập không tồn tại ! Hãy kiểm tra lại!");
                    break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Lỗi : Id nhập vào phải là số!");
            } catch (Exception e) {
                System.err.println("Lỗi: " + e.getMessage());
            }
        }
    }

    public void searchByCustomerName(Scanner scanner) {
        System.out.println("Nhập vào tên khách hàng bạn muốn tìm: ");
        String customerName = scanner.nextLine();
        orderList.stream()
                .filter(oder -> oder.getCustomerName().toLowerCase().contains(customerName.toLowerCase()))
                .forEach(System.out::println);
    }

    public void searchByPhoneNumber(Scanner scanner) {
        System.out.println("Nhập vào số điện thoại bạn cần tìm : ");
        String phoneNumber = scanner.nextLine();
        List<Order> result = orderList.stream()
                .filter(order -> order.getPhoneNumber().equals(phoneNumber))
                .toList();
        if (result.isEmpty()) {
            System.err.println("Không tìm thấy đơn hàng nào với số điện thoại đã nhập !");
        } else {
            result.forEach(System.out::println);
        }
    }

    public void orderStatistics() {
        int total = orderList.size();
        double totalPriceToDelivered = orderList.stream().mapToDouble(Order::getOrderAmount).sum();
        long pendingCount = orderList.stream().filter(order -> order.getStatus().equals("Pending")).count();
        long shippedCount = orderList.stream().filter(order -> order.getStatus().equals("Shipped")).count();
        long delivered = orderList.stream().filter(order -> order.getStatus().equals("Delivered")).count();

        System.out.println("Tổng số đơn hàng: " + total);
        System.out.println("Tổng doanh thu từ các đơn Delivered: " + totalPriceToDelivered);
        System.out.println("Số lượng đơn hàng theo từng trạng thái : ");
        System.out.println("Pending: " + pendingCount);
        System.out.println("Shipped: " + shippedCount);
        System.out.println("Delivered: " + delivered);
    }

    public void maxOder() {
        Order maxOder = orderList.stream().max(Comparator.comparing(Order::getOrderAmount)).orElse(null);
        if (maxOder != null) {
            System.out.println("Đơn hàng có giá trị lớn nhất là: ");
            System.out.println(maxOder);
        } else {
            System.err.println("Không có đơn hàng nào !");
        }
    }
}
