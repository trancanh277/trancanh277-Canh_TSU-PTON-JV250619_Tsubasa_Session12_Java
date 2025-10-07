package baitap02.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Appointment {
    // Fields
    private String appointmentId;
    private String patientName;
    private String phoneNumber;
    private LocalDate appointmentDate;
    private String doctor;
    // Constructors

    public Appointment() {
    }

    public Appointment(String appointmentId, String patientName, String phoneNumber, LocalDate appointmentDate, String doctor) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.phoneNumber = phoneNumber;
        this.appointmentDate = appointmentDate;
        this.doctor = doctor;
    }
// Methods

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public void inputData(Scanner scanner) {
        boolean loop = true;
        do {
            System.out.println("================================");
            System.out.println("Nhập thông tin lịch khám bệnh");
            System.out.println("1.Nhập mã lịch hẹn");
            System.out.println("2.Nhập tên bệnh nhân");
            System.out.println("3.Nhập số điện thoại");
            System.out.println("4.Nhập ngày hẹn khám");
            System.out.println("5.Nhập tên bác sĩ phụ trách");
            System.out.println("6.Thoát");
            System.out.print("Lựa chọn của bạn: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        appointmentIdInput(scanner);
                        break;
                    case 2:
                        patientNameInput(scanner);
                        break;
                    case 3:
                        phoneNumberInput(scanner);
                        break;
                    case 4:
                        this.appointmentDate = appointmentDateInput(scanner);
                        break;
                    case 5:
                        doctorInput(scanner);
                        break;
                    case 6:
                        loop = false;
                        break;
                    default:
                        System.err.println("Số bạn nhập phải từ 1-6 ");
                }
            } catch (NumberFormatException e) {
                System.err.println("Lỗi : Số nhập vào phải từ 1-6");
            } catch (Exception e) {
                System.err.println("Lỗi: " + e.getMessage());
            }
        } while (loop);
    }


    public void appointmentIdInput(Scanner scanner) {
        while (true) {
            System.out.println("Nhập mã (mã gồm chuỗi 6 ký tự không trùng lặp): ");
            String appointmentId = scanner.nextLine();
            if (!isValidAppointment(appointmentId)) {
                System.err.println("Mã bạn nhập không đúng ! Vui lòng nhập lại");
            } else {
                this.appointmentId = appointmentId;
                break;
            }
        }
    }

    public static boolean isValidAppointment(String appointmentId) {
        if (!appointmentId.matches("\\w{6}")) {
            return false;
        }
        long uniqueCharCount = appointmentId.chars().distinct().count();
        return uniqueCharCount == 6;
    }

    public void patientNameInput(Scanner scanner) {
        while (true) {
            System.out.println("Nhập tên (5-50 ký tự): ");
            String patientName = scanner.nextLine();
            if (!patientName.matches("^(?=.{5,50}$)[\\p{L} ]+$")) {
                System.err.println("Tên bệnh nhân phải từ 5-50 ký tự ! Vui lòng nhập lại!");
            } else {
                this.patientName = patientName;
                break;
            }
        }
    }

    public void phoneNumberInput(Scanner scanner) {
        while (true) {
            System.out.println("Nhập vào số điện thoại (Việt Nam): ");
            String phoneNumber = scanner.nextLine();
            if (!phoneNumber.matches("^0[35789]\\d{8}$")) {
                System.err.println("Số điện thoại bạn nhập không hợp lệ ! Vui lòng nhập lại!");
            } else {
                this.phoneNumber = phoneNumber;
                break;
            }
        }
    }

    public LocalDate appointmentDateInput(Scanner scanner) {
        LocalDate date = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        do {
            System.out.println("Nhập ngày hẹn (dd/MM/yyyy): ");
            String appointmentDate = scanner.nextLine();
            try {
                date = LocalDate.parse(appointmentDate, formatter);
            } catch (DateTimeParseException e) {
                System.err.println("Định dạng không đúng ! Vui lòng nhập lại!");
            }
        } while (date == null);
        return date;
    }

    public void doctorInput(Scanner scanner) {
        while (true) {
            System.out.println("Nhập vào tên bác (tối đa 200 ký tự): ");
            String doctor = scanner.nextLine();
            if (!doctor.matches("^(?=.{1,200}$)[\\p{L} ]+$")) {
                System.err.println("Tên bác sĩ tối đa là 200 ký tự !");
            } else {
                this.doctor = doctor;
                break;
            }
        }
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("Mã lịch hẹn: %s|Tên bệnh nhân: %s|Số điện thoại: %s|Ngày hẹn khám: %s|Bác sĩ phụ trách: %s", this.appointmentId, this.patientName, this.phoneNumber, this.appointmentDate.format(formatter), this.doctor);
    }
}
