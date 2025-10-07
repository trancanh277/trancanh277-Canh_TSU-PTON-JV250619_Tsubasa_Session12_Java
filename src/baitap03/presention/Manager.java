package baitap03.presention;

import baitap03.business.OrderBusiness;
import baitap03.entity.Order;

import java.util.Scanner;

public class Manager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderBusiness ob = new OrderBusiness();
        Order order = new Order();
        do {
            System.out.println("*************** QUẢN LÝ ĐƠN HÀNG ***************");
            System.out.println("1.Thêm đơn hàng ");
            System.out.println("2.Hiển thị danh sách đơn hàng ");
            System.out.println("3.Cập nhật trạng thái đơn hàng theo mã ");
            System.out.println("4.Xóa đơn hàng theo mã ");
            System.out.println("5.Tìm kiếm đơn hàng theo tên khách hàng ");
            System.out.println("6.Tìm kiếm đơn hàng theo số điện thoại");
            System.out.println("7.Thống kê ");
            System.out.println("8.Tìm kiếm đơn hàng có giá trị lớn nhất ");
            System.out.println("9.Thoát");
            System.out.print("Lựa chọn của bạn: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        ob.addOrder(ob.createOder(scanner));
                        break;
                    case 2:
                        ob.displayOrders();
                        break;
                    case 3:
                        ob.updateStatus(scanner);
                        break;
                    case 4:
                        ob.deleteOrderById(scanner);
                        break;
                    case 5:
                        ob.searchByCustomerName(scanner);
                        break;
                    case 6:
                        ob.searchByPhoneNumber(scanner);
                        break;
                    case 7:
                        ob.orderStatistics();
                        break;
                    case 8:
                        ob.maxOder();
                        break;
                    case 9:
                        System.exit(0);
                    default:
                        System.err.println("Lựa chọn từ 1-8!");
                }
            } catch (NumberFormatException e) {
                System.err.println("Số bạn nhập không phải là số ! Vui lòng nhập lại!");
            } catch (Exception e) {
                System.err.println("Lỗi: " + e.getMessage());
            }
        } while (true);
    }

}
