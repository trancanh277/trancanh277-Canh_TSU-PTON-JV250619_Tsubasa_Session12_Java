package baitap02.business;

import baitap02.entity.Appointment;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class AppointmentBusiness {
    private List<Appointment> appointments = new ArrayList<>();

    // Thêm lịch hẹn mới
    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    // Hiển thị danh sách lịch hẹn (sắp xếp theo ngày )
    public void displayAppointments() {
        appointments.stream()
                .sorted(Comparator.comparing(Appointment::getAppointmentDate))
                .forEach(System.out::println);
    }

    // Tìm kiếm bệnh nhân theo tên
    public void searchByName(String name) {
        List<Appointment> result = appointments.stream()
                .filter(ap -> ap.getPatientName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            System.err.println("Không tìm thấy lịch hẹn cho bệnh nhân: " + name);
        } else {
            result.forEach(System.out::println);
        }

    }

    // Cập nhật lịch hẹn theo mã
    public void updateAppointment(String id, Scanner scanner) {
        Optional<Appointment> opt = appointments.stream()
                .filter(ap -> ap.getAppointmentId().equals(id))
                .findFirst();
        opt.ifPresentOrElse(ap -> {
            System.out.println("Nhập tên mới: ");
            ap.setPatientName(scanner.nextLine());

            System.out.println("Nhập số điện thoại mới ");
            ap.setPhoneNumber(scanner.nextLine());

            System.out.println("Nhập ngày hẹn mới(yyyy-MM-dd): ");
            ap.setAppointmentDate(LocalDate.parse(scanner.nextLine()));

            System.out.println("Nhập bác sĩ mới :");
            ap.setDoctor(scanner.nextLine());

            System.out.println("Cập nhật thành công!");
        }, () -> System.out.println("Không tìm thấy lịch hẹn có mã : " + id));
    }

    // Xóa lịch hẹn
    public void deleteAppointment(String id) {
        appointments.removeIf(ap -> ap.getAppointmentId().equals(id));
    }

    // Thống kê
    public void statistics() {
        System.out.println("Tổng số lịch hẹn : " + appointments.size());
        Map<String, Long> byDoctor = appointments.stream().collect(Collectors.groupingBy(Appointment::getDoctor, Collectors.counting()));
        byDoctor.forEach((doctor, count) ->
                System.out.println("Bác sĩ : " + doctor + "|" + "Số lịch hẹn:" + count));

    }

}

// MySQL Workbench
