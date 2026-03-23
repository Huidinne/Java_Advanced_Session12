package Ex_05;

import common.ConsoleInput;
import common.DatabaseConnector;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Ex05Main {
    public static void main(String[] args) {
        InpatientService service = new InpatientService();

        try (Scanner scanner = new Scanner(System.in);
                Connection connection = DatabaseConnector.getConnection()) {

            boolean running = true;
            while (running) {
                printMenu();
                int choice = ConsoleInput.readInt(scanner, "Chọn chức năng: ");

                switch (choice) {
                    case 1 -> showPatients(service, connection);
                    case 2 -> addPatient(service, connection, scanner);
                    case 3 -> updateDisease(service, connection, scanner);
                    case 4 -> dischargeAndPrintFee(service, connection, scanner);
                    case 5 -> running = false;
                    default -> System.out.println("Lựa chọn không hợp lệ.");
                }
            }

            System.out.println("Kết thúc chương trình.");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối hoặc truy vấn: " + e.getMessage());
        }
    }

    private static void printMenu() {
        System.out.println("\n===== MENU RHMS =====");
        System.out.println("1. Danh sách bệnh nhân");
        System.out.println("2. Tiếp nhận bệnh nhân mới");
        System.out.println("3. Cập nhật bệnh án");
        System.out.println("4. Xuất viện và tính phí");
        System.out.println("5. Thoát");
    }

    private static void showPatients(InpatientService service, Connection connection) {
        try {
            List<Patient> patients = service.getAllPatients(connection);
            if (patients.isEmpty()) {
                System.out.println("Không có bệnh nhân nội trú.");
                return;
            }

            System.out.println("ID | Tên | Tuổi | Khoa");
            for (Patient patient : patients) {
                System.out.println(
                        patient.getId() + " | " + patient.getName() + " | " + patient.getAge() + " | "
                                + patient.getDepartment());
            }
        } catch (SQLException e) {
            System.out.println("Không thể tải danh sách: " + e.getMessage());
        }
    }

    private static void addPatient(InpatientService service, Connection connection, Scanner scanner) {
        try {
            String name = ConsoleInput.readRequired(scanner, "Tên: ");
            int age = ConsoleInput.readInt(scanner, "Tuổi: ");
            String department = ConsoleInput.readRequired(scanner, "Khoa: ");
            String disease = ConsoleInput.readRequired(scanner, "Bệnh lý: ");
            int admissionDays = ConsoleInput.readInt(scanner, "Số ngày nằm viện: ");

            int affected = service.addPatient(connection, name, age, department, disease, admissionDays);
            if (affected > 0) {
                System.out.println("Thêm bệnh nhân thành công.");
            } else {
                System.out.println("Không thể thêm bệnh nhân.");
            }
        } catch (SQLException e) {
            System.out.println("Không thể thêm bệnh nhân: " + e.getMessage());
        }
    }

    private static void updateDisease(InpatientService service, Connection connection, Scanner scanner) {
        try {
            int patientId = ConsoleInput.readInt(scanner, "Mã bệnh nhân: ");
            String disease = ConsoleInput.readRequired(scanner, "Bệnh lý mới: ");

            int affected = service.updateDiseaseById(connection, patientId, disease);
            if (affected > 0) {
                System.out.println("Cập nhật thành công.");
            } else {
                System.out.println("Không tìm thấy bệnh nhân.");
            }
        } catch (SQLException e) {
            System.out.println("Không thể cập nhật bệnh án: " + e.getMessage());
        }
    }

    private static void dischargeAndPrintFee(InpatientService service, Connection connection, Scanner scanner) {
        try {
            int patientId = ConsoleInput.readInt(scanner, "Mã bệnh nhân xuất viện: ");
            BigDecimal fee = service.calculateDischargeFee(connection, patientId);
            System.out.println("Tổng viện phí: " + fee);
        } catch (SQLException e) {
            System.out.println("Không thể tính viện phí: " + e.getMessage());
        }
    }
}
