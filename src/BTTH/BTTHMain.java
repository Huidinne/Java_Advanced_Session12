package BTTH;

import common.ConsoleInput;
import common.DatabaseConnector;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class BTTHMain {
    public static void main(String[] args) {
        PrescriptionRevenueService service = new PrescriptionRevenueService();

        try (Scanner scanner = new Scanner(System.in);
                Connection connection = DatabaseConnector.getConnection()) {

            boolean running = true;
            while (running) {
                System.out.println("\n===== BTTH QUẢN LÝ ĐƠN THUỐC =====");
                System.out.println("1. Khởi tạo bảng và thủ tục");
                System.out.println("2. Cập nhật tồn kho thuốc");
                System.out.println("3. Tìm thuốc theo khoảng giá");
                System.out.println("4. Tính tổng tiền một đơn thuốc");
                System.out.println("5. Thống kê doanh thu theo ngày");
                System.out.println("6. Thoát");
                int choice = ConsoleInput.readInt(scanner, "Chọn chức năng: ");

                switch (choice) {
                    case 1 -> initializeDatabase(service, connection);
                    case 2 -> updateStock(service, connection, scanner);
                    case 3 -> searchByPriceRange(service, connection, scanner);
                    case 4 -> calculatePrescriptionTotal(service, connection, scanner);
                    case 5 -> getRevenueByDate(service, connection, scanner);
                    case 6 -> running = false;
                    default -> System.out.println("Lựa chọn không hợp lệ.");
                }
            }

            System.out.println("Kết thúc chương trình.");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối hoặc truy vấn: " + e.getMessage());
        }
    }

    private static void initializeDatabase(PrescriptionRevenueService service, Connection connection) {
        try {
            service.initializeDatabaseObjects(connection);
            System.out.println("Đã tạo bảng và thủ tục thành công.");
        } catch (SQLException e) {
            System.out.println("Không thể khởi tạo dữ liệu: " + e.getMessage());
        }
    }

    private static void updateStock(PrescriptionRevenueService service, Connection connection, Scanner scanner) {
        try {
            int id = ConsoleInput.readInt(scanner, "Mã thuốc: ");
            int addedQuantity = ConsoleInput.readInt(scanner, "Số lượng thêm: ");
            int affected = service.updateMedicineStock(connection, id, addedQuantity);

            if (affected > 0) {
                System.out.println("Cập nhật tồn kho thành công.");
            } else {
                System.out.println("Không tìm thấy thuốc để cập nhật.");
            }
        } catch (SQLException e) {
            System.out.println("Không thể cập nhật tồn kho: " + e.getMessage());
        }
    }

    private static void searchByPriceRange(PrescriptionRevenueService service, Connection connection, Scanner scanner) {
        try {
            double minPrice = ConsoleInput.readDouble(scanner, "Giá thấp nhất: ");
            double maxPrice = ConsoleInput.readDouble(scanner, "Giá cao nhất: ");

            if (minPrice > maxPrice) {
                double temp = minPrice;
                minPrice = maxPrice;
                maxPrice = temp;
            }

            List<Medicine> medicines = service.findMedicinesByPriceRange(connection, minPrice, maxPrice);
            if (medicines.isEmpty()) {
                System.out.println("Không có thuốc trong khoảng giá đã nhập.");
                return;
            }

            System.out.println("ID | Tên thuốc | Giá | Tồn kho");
            for (Medicine medicine : medicines) {
                System.out.println(
                        medicine.getId() + " | " + medicine.getName() + " | " + medicine.getPrice() + " | "
                                + medicine.getStock());
            }
        } catch (SQLException e) {
            System.out.println("Không thể tìm thuốc: " + e.getMessage());
        }
    }

    private static void calculatePrescriptionTotal(PrescriptionRevenueService service, Connection connection,
            Scanner scanner) {
        try {
            int prescriptionId = ConsoleInput.readInt(scanner, "Mã đơn thuốc: ");
            BigDecimal total = service.calculatePrescriptionTotal(connection, prescriptionId);
            System.out.println("Tổng tiền đơn thuốc: " + total);
        } catch (SQLException e) {
            System.out.println("Không thể tính tổng tiền đơn thuốc: " + e.getMessage());
        }
    }

    private static void getRevenueByDate(PrescriptionRevenueService service, Connection connection, Scanner scanner) {
        try {
            String dateText = ConsoleInput.readRequired(scanner, "Ngày bán (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(dateText);
            BigDecimal revenue = service.getDailyRevenue(connection, date);
            System.out.println("Doanh thu ngày " + date + ": " + revenue);
        } catch (DateTimeParseException e) {
            System.out.println("Ngày không đúng định dạng yyyy-MM-dd.");
        } catch (SQLException e) {
            System.out.println("Không thể thống kê doanh thu: " + e.getMessage());
        }
    }
}
