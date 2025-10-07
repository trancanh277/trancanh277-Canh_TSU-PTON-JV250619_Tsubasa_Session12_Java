package baitap02.presention;

import baitap02.business.AppointmentBusiness;
import baitap02.entity.Appointment;

import java.util.Scanner;

public class AppointmentManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AppointmentBusiness business = new AppointmentBusiness();
        while (true) {
            System.out.println("************ QUẢN LÝ LỊCH HẸN ************");
            System.out.println("1.Thêm lịch hẹn");
            System.out.println("2.Hiển thị danh sách lịch hẹn");
            System.out.println("3.Tìm kiếm lịch hẹn theo tên bệnh nhân");
            System.out.println("4.Cập nhật lịch hẹn theo mã ");
            System.out.println("5.Xóa lịch hẹn theo mã ");
            System.out.println("6.Thống kê");
            System.out.println("7.Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    Appointment ap = new Appointment();
                    ap.inputData(scanner);
                    business.addAppointment(ap);
                    break;
                case 2:
                    business.displayAppointments();
                    break;
                case 3:
                    System.out.println("Nhập tên bệnh nhân cần tìm : ");
                    String name = scanner.nextLine();
                    business.searchByName(name);
                    break;
                case 4:
                    System.out.println("Nhập mã lịch hẹn cần cập nhật: ");
                    String updateId = scanner.nextLine();
                    business.updateAppointment(updateId, scanner);
                    break;
                case 5:
                    System.out.println("Nhập mã lịch hẹn cần xóa ");
                    String deleteId = scanner.nextLine();
                    business.deleteAppointment(deleteId);
                    break;
                case 6:
                    business.statistics();
                    break;
                case 7:
                    System.out.println("Thoát chương trình !");
                    System.exit(0);
                default:
                    System.err.println("Số lựa chọn phải từ 1-7");
            }
        }
    }
}
